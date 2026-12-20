class Solution {
    private double[] sumM;
    private double[] sumInv;
    private double[] sumProd;
    private double[] lazyM;
    private double[] lazyInv;

    public double extremumRatioSum(int[] nums) {
        int n = nums.length;
        int size = 4 * n;
        sumM = new double[size];
        sumInv = new double[size];
        sumProd = new double[size];
        lazyM = new double[size];
        lazyInv = new double[size];

        for (int i = 0; i < size; i++) {
            lazyM[i] = -1.0;
            lazyInv[i] = -1.0;
        }

        int[] maxStack = new int[n];
        int[] minStack = new int[n];
        int topMax = -1;
        int topMin = -1;

        double total = 0.0;

        for (int r = 0; r < n; r++) {
            double val = nums[r];
            double invVal = 1.0 / val;

            // Update max stack & range-assign M(l) = val
            while (topMax >= 0 && nums[maxStack[topMax]] <= nums[r]) {
                topMax--;
            }
            int lMax = (topMax == -1) ? 0 : maxStack[topMax] + 1;
            maxStack[++topMax] = r;
            updateMax(1, 0, n - 1, lMax, r, val);

            // Update min stack & range-assign inv_m(l) = 1.0 / val
            while (topMin >= 0 && nums[minStack[topMin]] >= nums[r]) {
                topMin--;
            }
            int lMin = (topMin == -1) ? 0 : minStack[topMin] + 1;
            minStack[++topMin] = r;
            updateInv(1, 0, n - 1, lMin, r, invVal);

            // All indices [0..r] are now active; sumProd[1] holds the sum for right endpoint r
            total += sumProd[1];
        }

        return total;
    }

    private void applyMax(int node, int start, int end, double x) {
        int len = end - start + 1;
        sumM[node] = x * len;
        sumProd[node] = x * sumInv[node];
        lazyM[node] = x;
    }

    private void applyInv(int node, int start, int end, double v) {
        int len = end - start + 1;
        sumInv[node] = v * len;
        sumProd[node] = v * sumM[node];
        lazyInv[node] = v;
    }

    private void push(int node, int start, int end) {
        if (start == end) return;
        int mid = (start + end) >>> 1;
        int left = node << 1;
        int right = left | 1;

        if (lazyM[node] != -1.0) {
            applyMax(left, start, mid, lazyM[node]);
            applyMax(right, mid + 1, end, lazyM[node]);
            lazyM[node] = -1.0;
        }
        if (lazyInv[node] != -1.0) {
            applyInv(left, start, mid, lazyInv[node]);
            applyInv(right, mid + 1, end, lazyInv[node]);
            lazyInv[node] = -1.0;
        }
    }

    private void pull(int node) {
        int left = node << 1;
        int right = left | 1;
        sumM[node] = sumM[left] + sumM[right];
        sumInv[node] = sumInv[left] + sumInv[right];
        sumProd[node] = sumProd[left] + sumProd[right];
    }

    private void updateMax(int node, int start, int end, int l, int r, double x) {
        if (l > end || r < start) return;
        if (l <= start && end <= r) {
            applyMax(node, start, end, x);
            return;
        }
        push(node, start, end);
        int mid = (start + end) >>> 1;
        updateMax(node << 1, start, mid, l, r, x);
        updateMax((node << 1) | 1, mid + 1, end, l, r, x);
        pull(node);
    }

    private void updateInv(int node, int start, int end, int l, int r, double v) {
        if (l > end || r < start) return;
        if (l <= start && end <= r) {
            applyInv(node, start, end, v);
            return;
        }
        push(node, start, end);
        int mid = (start + end) >>> 1;
        updateInv(node << 1, start, mid, l, r, v);
        updateInv((node << 1) | 1, mid + 1, end, l, r, v);
        pull(node);
    }
}