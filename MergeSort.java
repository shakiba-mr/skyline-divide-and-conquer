public class MergeSort {

    public static void sort(Building[] buildings) {
        Building[] temp = new Building[buildings.length];
        mergeSort(buildings, temp, 0, buildings.length - 1);
    }

    private static void mergeSort(Building[] buildings, Building[] temp, int left, int right) {
        if (left >= right) return;
        int mid = (left + right) / 2;
        mergeSort(buildings, temp, left, mid);
        mergeSort(buildings, temp, mid + 1, right);
        merge(buildings, temp, left, mid, right);
    }

    private static void merge(Building[] buildings, Building[] temp, int left, int mid, int right) {
        for (int k = left; k <= right; k++)
            temp[k] = buildings[k];

        int i = left, j = mid + 1, k = left;
        while (i <= mid && j <= right) {
            if (comesBeforeOrEqual(temp[i], temp[j]))
                buildings[k++] = temp[i++];
            else
                buildings[k++] = temp[j++];
        }
        while (i <= mid) buildings[k++] = temp[i++];
        while (j <= right) buildings[k++] = temp[j++];
    }

    private static boolean comesBeforeOrEqual(Building b1, Building b2) {
        if (b1.getLeft() != b2.getLeft()) return b1.getLeft() < b2.getLeft();
        if (b1.getRight() != b2.getRight()) return b1.getRight() < b2.getRight();
        return b1.getHeight() <= b2.getHeight();
    }
}
