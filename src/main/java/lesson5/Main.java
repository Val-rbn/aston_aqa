package lesson5;

public class Main {
    public static int sumMatrix(String[][] matrix) {
        int sum = 0;

        if (matrix.length != 4) {
            throw new MyArraySizeException("Массив должен быть 4x4");
        }

        for (int i = 0; i < matrix.length; i++) {
            if (matrix[i].length != 4) {
                throw new MyArraySizeException("Массив должен быть 4x4");
            }
        }

        for (int i = 0; i < matrix.length; i++){
            for (int j = 0; j < matrix[i].length; j++) {
                try {
                    int n = Integer.parseInt(matrix[i][j]);
                    sum = sum + n;
                } catch(NumberFormatException e) {
                    throw new MyArrayDataException("Ошибка типа ячейки", i, j);
                }
            }
        }

        return sum;
    }

    public static void main(String[] args) {
        String[][] data = {
                {"1", "2", "3", "4"},
                {"1", "2", "3", "4"},
                {"1", "2", "3", "4"},
                {"1", "2", "3", "4"},
        };

        try {
            int result = sumMatrix(data);

            System.out.println("Сумма всех ячеек: " + result);
        } catch (MyArraySizeException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (MyArrayDataException e) {
            System.out.println("Ошибка: " + e.getMessage());
            System.out.println("Ячейка: [" + e.getRow() + "][" + e.getCol() + "]");
        }

        System.out.println();

        int[] array = new int[10];

        try {
            array[-2] = 10;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Ошибка: " + e.getMessage());
            System.out.println("Класс ошибки: " + e.getClass());
        }
    }
}
