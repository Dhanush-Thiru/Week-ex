// Problem 1
import java.util.*;

class Transaction {
    String id;
    double fee;
    long timestamp;

    public Transaction(String id, double fee, long timestamp) {
        this.id = id;
        this.fee = fee;
        this.timestamp = timestamp;
    }
}

class BankingAudit {
    public static void bubbleSortAsc(List<Transaction> list) {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).fee > list.get(j + 1).fee) {
                    Transaction temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    public static void insertionSort(List<Transaction> list) {
        int n = list.size();
        for (int i = 1; i < n; ++i) {
            Transaction key = list.get(i);
            int j = i - 1;
            while (j >= 0 && (list.get(j).fee > key.fee || 
                  (list.get(j).fee == key.fee && list.get(j).timestamp > key.timestamp))) {
                list.set(j + 1, list.get(j));
                j = j - 1;
            }
            list.set(j + 1, key);
        }
    }
    
    public static List<Transaction> getHighFeeOutliers(List<Transaction> list) {
        List<Transaction> outliers = new ArrayList<>();
        for (Transaction t : list) {
            if (t.fee > 50.0) outliers.add(t);
        }
        return outliers;
    }
}

// Problem 2
class Client {
    String name;
    int riskScore;
    double accountBalance;
    
    public Client(String name, int riskScore, double accountBalance) {
        this.name = name;
        this.riskScore = riskScore;
        this.accountBalance = accountBalance;
    }
}

class RiskManagement {
    public static void bubbleSortAsc(Client[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].riskScore > arr[j + 1].riskScore) {
                    Client temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void insertionSortDesc(Client[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; ++i) {
            Client key = arr[i];
            int j = i - 1;
            while (j >= 0 && (arr[j].riskScore < key.riskScore || 
                  (arr[j].riskScore == key.riskScore && arr[j].accountBalance < key.accountBalance))) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
    }

    public static Client[] top10Risk(Client[] arr) {
        insertionSortDesc(arr);
        return Arrays.copyOfRange(arr, 0, Math.min(10, arr.length));
    }
}

// Problem 3
class Trade {
    String id;
    int volume;
    
    public Trade(String id, int volume) {
        this.id = id;
        this.volume = volume;
    }
}

class MarketAnalytics {
    public static void mergeSort(Trade[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private static void merge(Trade[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        Trade[] L = new Trade[n1];
        Trade[] R = new Trade[n2];
        System.arraycopy(arr, left, L, 0, n1);
        System.arraycopy(arr, mid + 1, R, 0, n2);
        
        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i].volume <= R[j].volume) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    public static void quickSort(Trade[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(Trade[] arr, int low, int high) {
        int pivot = arr[high].volume;
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (arr[j].volume >= pivot) {
                i++;
                Trade temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        Trade temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    public static Trade[] mergeSessions(Trade[] morning, Trade[] afternoon) {
        Trade[] result = new Trade[morning.length + afternoon.length];
        System.arraycopy(morning, 0, result, 0, morning.length);
        System.arraycopy(afternoon, 0, result, morning.length, afternoon.length);
        return result;
    }

    public static long totalVolume(Trade[] arr) {
        long total = 0;
        for (Trade t : arr) total += t.volume;
        return total;
    }
}

// Problem 4
class Asset {
    String symbol;
    double returnRate;
    double volatility;
    
    public Asset(String symbol, double returnRate, double volatility) {
        this.symbol = symbol;
        this.returnRate = returnRate;
        this.volatility = volatility;
    }
}

class PortfolioSort {
    public static void mergeSort(Asset[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private static void merge(Asset[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        Asset[] L = new Asset[n1];
        Asset[] R = new Asset[n2];
        System.arraycopy(arr, left, L, 0, n1);
        System.arraycopy(arr, mid + 1, R, 0, n2);
        
        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i].returnRate <= R[j].returnRate) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    public static void quickSort(Asset[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(Asset[] arr, int low, int high) {
        int mid = low + (high - low) / 2;
        Asset median = medianOf3(arr, low, mid, high);
        int pivotIndex = high;
        if (median == arr[low]) pivotIndex = low;
        else if (median == arr[mid]) pivotIndex = mid;
        
        Asset swap = arr[pivotIndex];
        arr[pivotIndex] = arr[high];
        arr[high] = swap;
        
        Asset pivot = arr[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (arr[j].returnRate > pivot.returnRate || 
               (arr[j].returnRate == pivot.returnRate && arr[j].volatility < pivot.volatility)) {
                i++;
                Asset temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        Asset temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    private static Asset medianOf3(Asset[] arr, int a, int b, int c) {
        if ((arr[a].returnRate > arr[b].returnRate) ^ (arr[a].returnRate > arr[c].returnRate)) 
            return arr[a];
        else if ((arr[b].returnRate < arr[a].returnRate) ^ (arr[b].returnRate < arr[c].returnRate)) 
            return arr[b];
        else
            return arr[c];
    }
}

// Problem 5
class LogResult {
    int index;
    int comparisons;
    int count;
}

class TransactionLogs {
    public static LogResult linearSearch(String[] arr, String target) {
        LogResult res = new LogResult();
        res.index = -1;
        for (int i = 0; i < arr.length; i++) {
            res.comparisons++;
            if (arr[i].equals(target)) {
                if (res.index == -1) res.index = i;
            }
        }
        return res;
    }

    public static LogResult binarySearch(String[] arr, String target) {
        LogResult res = new LogResult();
        int low = 0, high = arr.length - 1;
        res.index = -1;
        
        while (low <= high) {
            res.comparisons++;
            int mid = low + (high - low) / 2;
            int cmp = arr[mid].compareTo(target);
            if (cmp == 0) {
                res.index = mid;
                break;
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        
        if (res.index != -1) {
            int left = res.index;
            while (left >= 0 && arr[left].equals(target)) { 
                res.count++; 
                left--; 
            }
            int right = res.index + 1;
            while (right < arr.length && arr[right].equals(target)) { 
                res.count++; 
                right++; 
            }
            res.count--; 
        }
        return res;
    }
}

// Problem 6
class RiskSearch {
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }

    public static int binarySearchInsertion(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) return mid;
            else if (arr[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return low;
    }

    public static int findFloor(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int floor = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) return arr[mid];
            else if (arr[mid] < target) {
                floor = arr[mid];
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return floor;
    }

    public static int findCeiling(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int ceil = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) return arr[mid];
            else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                ceil = arr[mid];
                high = mid - 1;
            }
        }
        return ceil;
    }
}
