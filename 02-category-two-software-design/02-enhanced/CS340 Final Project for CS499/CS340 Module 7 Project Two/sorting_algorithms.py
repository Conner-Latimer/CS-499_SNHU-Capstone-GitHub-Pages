import time
import copy
class AnimalSorter:
    @staticmethod
    def _compare_records(record_a, record_b, primary_key, secondary_key):
        val_a1 = str(record_a.get(primary_key, "")).lower()
        val_b1 = str(record_b.get(primary_key, "")).lower()

        if val_a1 < val_b1:
            return True
        elif val_a1 > val_b1:
            return False
        else:
            val_a2 = record_a.get(secondary_key, 0)
            val_b2 = record_b.get(secondary_key, 0) 

            try:
                return float(val_a2) <= float(val_b2)
            except (ValueError, TypeError):
                return str(val_a2).lower() <= str(val_b2).lower()

    @classmethod
    def _partition(cls, data_list, low, high, primary_key, secondary_key):
        pivot = data_list[high]
        i = low - 1

        for j in range(low, high):
            if cls._compare_records(data_list[j], pivot, primary_key, secondary_key):
                i += 1
                data_list[i], data_list[j] = data_list[j], data_list[i]

        data_list[i + 1], data_list[high] = data_list[high], data_list[i + 1]
        return i + 1

    @classmethod
    def quick_sort(cls, data_list, low, high, primary_key="breed", secondary_key="age_upon_outcome_in_weeks"):
        if low < high:
            pivot_index = cls._partition(data_list, low, high, primary_key, secondary_key)
            cls.quick_sort(data_list, low, pivot_index - 1, primary_key, secondary_key)
            cls.quick_sort(data_list, pivot_index + 1, high, primary_key, secondary_key)


    @classmethod
    def sort_records(cls, records, primary_key="breed", secondary_key="age_upon_outcome_in_weeks"):
        if not records or len(records) <= 1:
            return records, 0.0

        sorted_data = list(records)
        
        start_time = time.perf_counter()
        cls.quick_sort(sorted_data, 0, len(sorted_data) - 1, primary_key, secondary_key)
        end_time = time.perf_counter()

        elapsed_ms = (end_time - start_time) * 1000
        return sorted_data, elapsed_ms

    @classmethod
    def run_benchmark(cls, sample_records, primary_key="breed", secondary_key="age_upon_outcome_in_weeks"):
        n = len(sample_records)
        if n == 0:
            print("No records available for benchmarking.")
            return

        # 1. Benchmark Custom Quick Sort O(N log N)
        _, qs_time_ms = cls.sort_records(sample_records, primary_key, secondary_key)

        # 2. Benchmark Baseline Bubble Sort O(N^2) on a subset (capped at 1,500 items so it doesn't freeze)
        test_limit = min(n, 1500)
        bubble_data = copy.copy(sample_records[:test_limit])
        
        b_start = time.perf_counter()
        for i in range(test_limit):
            for j in range(0, test_limit - i - 1):
                if not cls._compare_records(bubble_data[j], bubble_data[j + 1], primary_key, secondary_key):
                    bubble_data[j], bubble_data[j + 1] = bubble_data[j + 1], bubble_data[j]
        b_end = time.perf_counter()
        bs_time_ms = (b_end - b_start) * 1000

        print(f"--- Algorithmic Complexity Benchmark (N = {test_limit} records) ---")
        print(f"Custom Multi-Key Quick Sort [O(N log N)]: {qs_time_ms:.4f} ms")
        print(f"Unoptimized Bubble Sort     [O(N^2)]    : {bs_time_ms:.4f} ms")
        if qs_time_ms > 0:
            print(f"Performance Gain: Quick Sort is ~{bs_time_ms / qs_time_ms:.1f}x faster.")
