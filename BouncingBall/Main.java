package BouncingBall;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    static int arr[][];
    static int currCol=0;
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the matrix dimension m x n");
        System.out.println("enter m");
        int m=sc.nextInt();
        System.out.println("enter n");
        int n=sc.nextInt();
        arr=new int[m][n];

        currCol=n-1;
        arr[m-1][currCol]=1;

        while (true)
        {
            System.out.println("1.change column position 2.bounce 3.add obstacles 7.print 8.exit");
            int choice= sc.nextInt();
            if (choice==1)
            {
                System.out.println("enter the column position");
                int position=sc.nextInt();
                changePosition(position);
            }
            else if (choice==7)
            {
                print();
            } else if (choice==2) {
                System.out.println("1.top left 2.straight top  3.top right");
                int option= sc.nextInt();
                bounce3(option);
                System.out.println("after bouncing");
                print();
            } else if (choice==3) {
                addObstacles();

            } else if (choice==8) {
                System.out.println("terminated!");
                break;

            }
        }
    }
    public static void changePosition(int position)
    {
        if(position<0||position>=arr[0].length)
        {
            System.out.println("Invalid position");
            return;
        }
        arr[arr.length-1][currCol]=0;
        arr[arr.length-1][position]=1;
       currCol=position;
        System.out.println("after changing");
        print();

    }
    public static void print()
    {
        for(int i=0;i<arr.length;i++)
        System.out.println(Arrays.toString(arr[i]));
    }
    public static void bounce3(int option)
    {
        int m=arr.length,n=arr[0].length;
        int dirrow=-1,dircol=1;
        if(option==3)
        {
            dirrow=-1;dircol=1;
        }
        else if(option==1)
        {
            dirrow=-1;dircol=-1;

        }
        else {
            straightBounce();
            return;
        }


        int startr= arr.length-1, startc=currCol,row= arr.length-1,col=currCol;
        boolean changed=false;
        while(true)
        {
            if(changed)
            {
                changed=false;
                startr=row;startc=col;
            }
            int r=row+dirrow;
            int c=col+dircol;


            if(r== arr.length-1)
            {
                arr[m-1][currCol]=0;
                currCol=c;
                System.out.println(currCol+" "+c);
                arr[m-1][currCol]=1;
                break;
            }
            if((r==0&&c==0)||(r==0&&c==arr[0].length-1))
            {
                if(startr==arr.length-1)
                {
                    arr[m-1][currCol]=0;
                    currCol=startc;
                    arr[m-1][currCol]=1;
                    break;
                }
                else
                {
                    System.out.println("not possible");
                    break;
                }
            }

            if(c>=n||(r>=0&&r<m&&c+1<n&&arr[r][c+1]==-1)) {//right side
                if(dirrow==-1&&dircol==1)
                {
                    dircol=-1;
                }
                else if(dirrow==1&&dircol==1)
                    dircol=-1;
                changed=true;
                if(c>=n)
                continue;
            }
            if(r<0||(r-1>=0&&c>=0&&c<n&&arr[r-1][c]==-1))
            {//top side
                if(dirrow==-1&&dircol==1)
                {
                    dircol=1;
                    dirrow=1;
                }
                else if(dirrow==-1&&dircol==-1)
                {
                    dirrow=1;
                    dircol=-1;
                }
                changed=true;
                if(r<0)
                continue;
            }
            if(c<0||(c-1>=0&&r>=0&&r<m&&arr[r][c-1]==-1))
            {//left side
                if(dirrow==-1&&dircol==-1)
                {
                    dircol=1;
                }
                else if(dirrow==1&&dircol==-1)
                {

                    dircol=1;
                }
                changed=true;
                if(c<0)
                continue;
            }
            if(r>=m||(r+1<m&&c>=0&&c<n&&arr[r+1][c]==-1))
            {//down side obstacles

                if(dirrow==1&&dircol==1)
                {
                    dirrow=-1;
                }
                else if(dirrow==1&&dircol==-1)
                {

                    dirrow=-1;
                }
                changed=true;
                if(r>=m)
                continue;

            }
            //diagonal obstacles
            if(dirrow==1&&dircol==-1)
            {
                int newrow=r+1;
                int newcol=c-1;
                if(newrow>=0&&newrow<m&&newcol>=0&&newcol<n&&arr[newrow][newcol]==-1) {
                    System.out.println("diagonal bounced back to start position!");
                    break;
                }
            }
            if(dirrow==1&&dircol==1)
            {
                int newrow=r+1;
                int newcol=c+1;
                if(newrow>=0&&newrow<m&&newcol>=0&&newcol<n&&arr[newrow][newcol]==-1) {
                    System.out.println("diagonal bounced back to start position!");
                    break;
                }
            }
            if(dirrow==-1&&dircol==1)
            {
                int newrow=r-1;
                int newcol=c+1;
                if(newrow>=0&&newrow<m&&newcol>=0&&newcol<n&&arr[newrow][newcol]==-1) {
                    System.out.println("diagonal bounced back to start position!");
                    break;
                }
            }
            if(dirrow==-1&&dircol==-1)
            {
                int newrow=r-1;
                int newcol=c-1;
                if(newrow>=0&&newrow<m&&newcol>=0&&newcol<n&&arr[newrow][newcol]==-1) {
                    System.out.println("diagonal bounced back to start position!");
                    break;
                }
            }
            row=r;col=c;
            System.out.println("row: "+row+" col: "+col);
        }

    }
    public static void straightBounce()
    {
        System.out.println("straight bounce! no change!");

    }
    public static void addObstacles()
    {
        Scanner sc=new Scanner(System.in);
        int m=arr.length,n=arr[0].length;
        while(true)
        {
            System.out.println("enter valid obstacles points");
            System.out.println("enter row index");
            int r=sc.nextInt();
            if(r<0||r>=m)
            {
                System.out.println("enter valid points");
                continue;
            }
            System.out.println("enter column index");
               int c=sc.nextInt();
            if(c<0||c>=n)
            {
                System.out.println("enter valid points");
               continue;
            }
            arr[r][c]=-1;
        }
        //-1-obstacles 1-ball 0-nothing


    }
}
