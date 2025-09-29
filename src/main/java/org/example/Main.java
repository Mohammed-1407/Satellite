package org.example;

import java.io.*;
import java.util.*;

class Satellite
{

    static int[][] oldImage;
    static int[][] newImage;
    static int noOfRows, noOfCols;

    public static void main(String[] args) {
        try
        {
            BufferedReader reader = new BufferedReader(new FileReader("input.txt"));
            noOfRows = Integer.parseInt(reader.readLine().trim());
            noOfCols = Integer.parseInt(reader.readLine().trim());

            oldImage = new int[noOfRows][noOfCols];
            newImage = new int[noOfRows][noOfCols];

            readImage(reader, oldImage);
            readImage(reader, newImage);
            reader.close();

            int x1 = findBoundary(true, true);
            int x2 = findBoundary(true, false);
            int y1 = findBoundary(false, true);
            int y2 = findBoundary(false, false);

            if (x1 > x2 || y1 > y2)
            {
                System.out.println("The two images are the same");
            }
            else
            {
                System.out.println((x1 + 1) + " " + (y1 + 1) + " " + (x2 + 1) + " " + (y2 + 1));
            }

        } catch (IOException e)
        {
            System.err.println("Error reading input file: " + e.getMessage());
        }
    }

    private static void readImage(BufferedReader reader, int[][] image) throws IOException
    {
        for (int row = 0; row < noOfRows; row++)
        {
            String[] parts = reader.readLine().trim().split("\\s+");
            for (int col = 0; col < noOfCols; col++)
            {
                image[row][col] = Integer.parseInt(parts[col]);
            }
        }
    }

    private static int findBoundary(boolean isRow, boolean isStart)
    {
        int start = isStart ? 0 : (isRow ? noOfRows - 1 : noOfCols - 1);
        int end = isStart ? (isRow ? noOfRows : noOfCols) : -1;
        int step = isStart ? 1 : -1;

        for (int i = start; i != end; i += step)
        {
            if (!isEqual(i, isRow))
            {
                return i;
            }
        }
        return isStart ? noOfRows : -1;
    }


    private static boolean isEqual(int index, boolean isRow) {
        if (isRow)
        {
            for (int col = 0; col < noOfCols; col++)
            {
                if (oldImage[index][col] != newImage[index][col])
                {
                    return false;
                }
            }
        }
        else
        {
            for (int row = 0; row < noOfRows; row++)
            {
                if (oldImage[row][index] != newImage[row][index])
                {
                    return false;
                }
            }
        }
        return true;
    }
}