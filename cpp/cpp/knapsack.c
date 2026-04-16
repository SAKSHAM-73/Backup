#include <stdio.h>
void swap(float *a, float *b) {
    float temp = *a;
    *a = *b;
    *b = temp;
}
void maxHeapify(float ppw[][2], int n, int i) {
    int largest = i;
    int left = 2 * i + 1;
    int right = 2 * i + 2;
    if (left < n && ppw[left][0] > ppw[largest][0]) {
        largest = left;
    }
    if (right < n && ppw[right][0] > ppw[largest][0]) {
        largest = right;
    }
    if (largest != i) {
        swap(&ppw[i][0], &ppw[largest][0]);
        swap(&ppw[i][1], &ppw[largest][1]);
        maxHeapify(ppw, n, largest);
    }
}
void heapSort(float ppw[][2], int n) {
    for (int i = n / 2 - 1; i >= 0; i--) {
        maxHeapify(ppw, n, i);
    }
    for (int i = n - 1; i > 0; i--) {
        swap(&ppw[0][0], &ppw[i][0]);
        swap(&ppw[0][1], &ppw[i][1]);
        maxHeapify(ppw, i, 0);
    }
}
int main() {
    int profit[] = {12, 24, 40, 54};
    int weight[] = {11, 3, 9, 22};
    float ppweight[4][2];
    int sack = 30;
    float totalProfit = 0.0f;

    for (int k = 0; k < 4; k++) {
        ppweight[k][0] = (1.0 * profit[k]) / weight[k];
        ppweight[k][1] = k;
    }
    heapSort(ppweight, 4);
    int i = 3;
    while (sack > 0 && i >= 0) {
        int idx = (int)ppweight[i][1];
        if (sack >= weight[idx]) {
            sack -= weight[idx];
            totalProfit += profit[idx];
            printf("Item %.0f fully taken\n", ppweight[i][1]);
        } else {
            float fractional = (1.0 * sack) / weight[idx];
            totalProfit += fractional * profit[idx];
            printf("Item %.0f partially %.2f taken\n", ppweight[i][1], fractional);
            sack = 0;
        }
        i--;
    }
    printf("Profit = %.2f\n", totalProfit);
    return 0;
}