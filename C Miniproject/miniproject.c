#include <stdio.h>
#include <stdlib.h>
#include <string.h>
int checklogin(char user[], char pass[], char file[])
{
    FILE *fp;
    char user1[20], pass1[20];

    fp = fopen(file, "r");

    if (fp == NULL)
    {
        printf("\nFile Open Error!");
        return 0;
    }

    if (fscanf(fp, "%19s%19s", user1, pass1) != 2)
    {
        fclose(fp);
        return 0;
    }

    fclose(fp);

    if (strcmp(user, user1) == 0 &&
        strcmp(pass, pass1) == 0)
        return 1;

    return 0;
}

struct book
{
    int Id;
    char Name[50], Author[50], Publication[50];
    int Qty, Cost;
    float Total;
};

void add()
{
    struct book B;
    FILE *fp;

    fp = fopen("book.txt", "a");

    if (fp == NULL)
    {
        printf("\nFile open error!");
        return;
    }

    printf("\nEnter Book ID: ");
    scanf("%d", &B.Id);

    printf("Enter Book Name: ");
    scanf("%49s", B.Name);

    printf("Enter Author Name: ");
    scanf("%49s", B.Author);

    printf("Enter Publication: ");
    scanf("%49s", B.Publication);

    printf("Enter Quantity: ");
    scanf("%d", &B.Qty);

    printf("Enter Cost: ");
    scanf("%d", &B.Cost);

    B.Total = B.Cost * B.Qty;

    fprintf(fp, "%d %s %s %s %d %d %.2f\n",
            B.Id, B.Name, B.Author,
            B.Publication, B.Qty, B.Cost, B.Total);

    fclose(fp);

    printf("\nRecord added successfully!");
}

void display()
{
    struct book B;
    FILE *fp;
    int count = 0;

    fp = fopen("book.txt", "r");

    if (fp == NULL)
    {
        printf("\nNo book records found!");
        return;
    }

    printf("\n-------------------------------------------------------------");
    printf("\nID\tName\tAuthor\tPublication\tQty\tCost\tTotal");
    printf("\n-------------------------------------------------------------");

    while (fscanf(fp, "%d %49s %49s %49s %d %d %f",
                  &B.Id, B.Name, B.Author, B.Publication,
                  &B.Qty, &B.Cost, &B.Total) == 7)
    {
        count++;

        printf("\n%d\t%s\t%s\t%s\t%d\t%d\t%.2f",
               B.Id, B.Name, B.Author, B.Publication,
               B.Qty, B.Cost, B.Total);
    }

    fclose(fp);

    printf("\n-------------------------------------------------------------");
    printf("\nTotal Records = %d", count);
}

void search(int id)
{
    struct book B;
    FILE *fp;
    int count = 0;

    fp = fopen("book.txt", "r");

    if (fp == NULL)
    {
        printf("\nFile open error!");
        return;
    }

    while (fscanf(fp, "%d %49s %49s %49s %d %d %f",
                  &B.Id, B.Name, B.Author, B.Publication,
                  &B.Qty, &B.Cost, &B.Total) == 7)
    {
        if (B.Id == id)
        {
            count++;

            printf("\nBook ID: %d", B.Id);
            printf("\nBook Name: %s", B.Name);
            printf("\nAuthor: %s", B.Author);
            printf("\nPublication: %s", B.Publication);
            printf("\nQuantity: %d", B.Qty);
            printf("\nCost: %d", B.Cost);
            printf("\nTotal: %.2f\n", B.Total);
        }
    }

    fclose(fp);

    if (count == 0)
        printf("\nRecord not found!");
    else
        printf("\nRecord found %d time(s).", count);
}

void delete(int id)
{
    struct book B;
    FILE *fp, *fp1;
    int count = 0;

    fp = fopen("book.txt", "r");

    if (fp == NULL)
    {
        printf("\nFile open error!");
        return;
    }

    fp1 = fopen("temp.txt", "w");

    if (fp1 == NULL)
    {
        printf("\nTemporary file open error!");
        fclose(fp);
        return;
    }

    while (fscanf(fp, "%d %49s %49s %49s %d %d %f",
                  &B.Id, B.Name, B.Author, B.Publication,
                  &B.Qty, &B.Cost, &B.Total) == 7)
    {
        if (B.Id == id)
        {
            count++;
        }
        else
        {
            fprintf(fp1, "%d %s %s %s %d %d %.2f\n",
                    B.Id, B.Name, B.Author,
                    B.Publication, B.Qty, B.Cost, B.Total);
        }
    }

    fclose(fp);
    fclose(fp1);

    if (remove("book.txt") != 0 ||
        rename("temp.txt", "book.txt") != 0)
    {
        printf("\nFile replacement error!");
        return;
    }

    if (count == 0)
        printf("\nRecord not found!");
    else
        printf("\nTotal records deleted = %d", count);
}

void update(int id)
{
    struct book B;
    FILE *fp, *fp1;
    int count = 0;

    fp = fopen("book.txt", "r");

    if (fp == NULL)
    {
        printf("\nFile open error!");
        return;
    }

    fp1 = fopen("temp.txt", "w");

    if (fp1 == NULL)
    {
        printf("\nTemporary file open error!");
        fclose(fp);
        return;
    }

    while (fscanf(fp, "%d %49s %49s %49s %d %d %f",
                  &B.Id, B.Name, B.Author, B.Publication,
                  &B.Qty, &B.Cost, &B.Total) == 7)
    {
        if (B.Id == id)
        {
            count++;

            printf("\nEnter New Book Name: ");
            scanf("%49s", B.Name);

            printf("Enter New Author Name: ");
            scanf("%49s", B.Author);

            printf("Enter New Publication: ");
            scanf("%49s", B.Publication);

            printf("Enter New Quantity: ");
            scanf("%d", &B.Qty);

            printf("Enter New Cost: ");
            scanf("%d", &B.Cost);

            B.Total = B.Cost * B.Qty;
        }

        fprintf(fp1, "%d %s %s %s %d %d %.2f\n",
                B.Id, B.Name, B.Author,
                B.Publication, B.Qty, B.Cost, B.Total);
    }

    fclose(fp);
    fclose(fp1);

    if (remove("book.txt") != 0 ||
        rename("temp.txt", "book.txt") != 0)
    {
        printf("\nFile replacement error!");
        return;
    }

    if (count == 0)
        printf("\nRecord not found!");
    else
        printf("\nTotal records updated = %d", count);
}

int main()
{
    char ch, user[20], pass[20];
    int choice, x, id;

    do
    {
        printf("\n\n================================");
        printf("\n          LOGIN SECTION");
        printf("\n================================");
        printf("\n1. Admin Login");
        printf("\n2. Customer Login");
        printf("\n3. Exit");

        printf("\nEnter your choice: ");
        scanf("%d", &choice);

        switch (choice)
        {
            case 1:
                printf("\nEnter Admin Username: ");
                scanf("%19s", user);

                printf("Enter Admin Password: ");
                scanf("%19s", pass);

                x = checklogin(user, pass, "admin.txt");

                if (x == 1)
                {
                    do
                    {
                        printf("\n\n========== ADMIN MENU ==========");
                        printf("\n1. Add Record");
                        printf("\n2. Display Record");
                        printf("\n3. Search Record");
                        printf("\n4. Delete Record");
                        printf("\n5. Update Record");
                        printf("\n6. Exit");

                        printf("\nEnter your choice: ");
                        scanf("%d", &choice);

                        switch (choice)
                        {
                            case 1:
                                add();
                                break;

                            case 2:
                                display();
                                break;

                            case 3:
                                printf("\nEnter Book ID: ");
                                scanf("%d", &id);
                                search(id);
                                break;

                            case 4:
                                printf("\nEnter Book ID to Delete: ");
                                scanf("%d", &id);
                                delete(id);
                                break;

                            case 5:
                                printf("\nEnter Book ID to Update: ");
                                scanf("%d", &id);
                                update(id);
                                break;

                            case 6:
                                printf("\nAdmin Logout!");
                                break;

                            default:
                                printf("\nInvalid Choice!");
                        }

                        if (choice != 6)
                        {
                            printf("\n\nContinue Admin Menu (y/n): ");
                            scanf(" %c", &ch);
                        }
                        else
                            ch = 'n';

                    } while (ch == 'y' || ch == 'Y');
                }
                else
                {
                    printf("\nInvalid Admin Username or Password!");
                }
                break;

            case 2:
                printf("\nEnter Customer Username: ");
                scanf("%19s", user);

                printf("Enter Customer Password: ");
                scanf("%19s", pass);

                x = checklogin(user, pass, "customer.txt");

                if (x == 1)
                {
                    do
                    {
                        printf("\n\n========= CUSTOMER MENU =========");
                        printf("\n1. Display Records");
                        printf("\n2. Search Record");
                        printf("\n3. Exit");

                        printf("\nEnter your choice: ");
                        scanf("%d", &choice);

                        switch (choice)
                        {
                            case 1:
                                display();
                                break;

                            case 2:
                                printf("\nEnter Book ID: ");
                                scanf("%d", &id);
                                search(id);
                                break;

                            case 3:
                                printf("\nCustomer Logout!");
                                break;

                            default:
                                printf("\nInvalid Choice!");
                        }

                        if (choice != 3)
                        {
                            printf("\n\nContinue Customer Menu (y/n): ");
                            scanf(" %c", &ch);
                        }
                        else
                            ch = 'n';

                    } while (ch == 'y' || ch == 'Y');
                }
                else
                {
                    printf("\nInvalid Customer Username or Password!");
                }
                break;

            case 3:
                printf("\nThank you for using Library Management System!");
                exit(0);

            default:
                printf("\nInvalid Choice!");
        }

        printf("\n\nContinue Login Section (y/n): ");
        scanf(" %c", &ch);

    } while (ch == 'y' || ch == 'Y');

    return 0;
}
