#include<iostream>
#include<iomanip>
#include<fstream>
#include<stdlib.h>
#include<string.h>
using namespace std;
int checkuser(char user[20],char pass[20],char fname[20])
{
	char u[20],p[20];
	fstream obj;
	obj.open(fname,ios::in);
	obj>>u;
	obj>>p;
	obj.close();
	if(strcmp(u,user)==0 && strcmp(p,pass)==0)
	{
		return 1;
	}
	return 0;
}
class Inventary
{
	private:
				int pid;
				char pname[20];
				float pcost;
				int pquty;
				float ptotal;
	public:
				void get();
				void getupdate();
				void put();
				void add();
				void display();
				void search(int id);
				void Delete(int id);
				void update(int id);
};
void Inventary::get()
{
		cout<<"\n\t Enter the product Id:";
		cin>>pid;
		cout<<"\n\t Enter the product name:";
		cin>>pname;
		cout<<"\n\t Enter the product cost in Rs:";
		cin>>pcost;
		cout<<"\n\t Enter the product quentity:";
		cin>>pquty;
		ptotal=pquty*pcost;
}
void Inventary::getupdate()
{
		cout<<"\n\t Enter the product name:";
		cin>>pname;
		cout<<"\n\t Enter the product cost in Rs:";
		cin>>pcost;
		cout<<"\n\t Enter the product quentity:";
		cin>>pquty;
		ptotal=pquty*pcost;
}
void Inventary::put()
{
		cout<<"\n\t"<<setiosflags(ios::left)<<setw(5)<<pid<<setw(20)<<pname<<setw(10)<<pcost<<setw(5)<<pquty<<setw(10)<<ptotal;
}
void Inventary::add()
{
		Inventary objI;
		fstream objf;
		objf.open("data.txt",ios::app|ios::binary);
		if(objf.good())
		{
			objI.get();
			objf.write((char*)&objI,sizeof(objI));
			if(objf.good())
			{
					cout<<"\n\t Record added successfully";
			}
			else
			{
					cout<<"\n\t Record added fails";
			}
			objf.close();
		}
		else
		{
			cout<<"\n\t data.txt file open error in add module";
		}
}
void Inventary::display()
{
		Inventary objI;
		fstream objf;
		objf.open("data.txt",ios::in|ios::binary);
		if(objf.good())
		{
			while(objf.read((char*)&objI,sizeof(objI)))
			{
					objI.put();
			}
			objf.close();
		}
		else
		{
			cout<<"\n\t data.txt file open error in display module";
		}
}
void Inventary::search(int id)
{
		int x=0;
		Inventary objI;
		fstream objf;
		objf.open("data.txt",ios::in|ios::binary);
		if(objf.good())
		{
			while(objf.read((char*)&objI,sizeof(objI)))
			{
					if(objI.pid==id)
					{
							objI.put();
							x++;
					}
			}
			objf.close();
			if(x==0)
			{
					cout<<"\n\t Record not found";
			}
			else
			{
					cout<<"\n\t Record found"<<x<<"Times";
			}
		}
		else
		{
			cout<<"\n\t data.txt file open error in search module";
		}
}
void Inventary::Delete(int id)
{
		int x=0;
		Inventary objI;
		fstream objf,objt;
		objf.open("data.txt",ios::in|ios::binary);
		if(objf.good())
		{
			objt.open("temp.txt",ios::out|ios::binary);
			while(objf.read((char*)&objI,sizeof(objI)))
			{
					if(objI.pid==id)
					{
							x++;
					}
					else
					{
						objt.write((char*)&objI,sizeof(objI));
					}
			}
			objf.close();
			objt.close();
			remove("data.txt");
			rename("temp.txt","data.txt");
			if(x==0)
			{
					cout<<"\n\t Record not found";
			}
			else
			{
					cout<<"\n\t Record deleted"<<x<<"Times";
			}
		}
		else
		{
			cout<<"\n\t data.txt file open error in delete module";
		}
}
void Inventary::update(int id)
{
		int x=0;
		Inventary objI;
		fstream objf,objt;
		objf.open("data.txt",ios::in|ios::binary);
		if(objf.good())
		{
			objt.open("temp.txt",ios::out|ios::binary);
			while(objf.read((char*)&objI,sizeof(objI)))
			{
					if(objI.pid==id)
					{
							objI.getupdate();
							objt.write((char*)&objI,sizeof(objI));
							x++;
					}
					else
					{
						objt.write((char*)&objI,sizeof(objI));
					}
			}
			objf.close();
			objt.close();
			remove("data.txt");
			rename("temp.txt","data.txt");
			if(x==0)
			{
					cout<<"\n\t Record not found";
			}
			else
			{
					cout<<"\n\t Record updated"<<x<<"Times";
			}
		}
		else
		{
			cout<<"\n\t data.txt file open error in update module";
		}
}

int main()
{
	int choice,x,id;
	char ch,user[20],pass[20];
	Inventary obj;
	do
	{
		system("clear");
		cout<<"\n\t----------------------------";
		cout<<"\n\t\t Welcome To Inventary Management System**";
		cout<<"\n\t----------------------------";
		cout<<"\n\t ----------------------------";
		cout<<"\n\t Login section";
		cout<<"\n\t----------------------------";
		cout<<"\n\t 1.admin login";
		cout<<"\n\t 2.custmer login";
		cout<<"\n\t 3.Exit";
		cout<<"\n\t----------------------------";
		cout<<"\n\t Enter your choice(1-3):";
		cin>>choice;
		cout<<"\n\t----------------------------";
		switch(choice)
		{
			case 1:
				cout<<"\n\t Enter user name:";
				cin>>user;
				cout<<"\n\t Enter user password:";
				cin>>pass;
				x=checkuser(user,pass,"admin.txt");
				if(x==1)
				{
					do
					{
						system("clear");
						cout<<"\n\t ----------------------------";
						cout<<"\n\t admin menu section";
						cout<<"\n\t----------------------------";
						cout<<"\n\t 1.Add record";
						cout<<"\n\t 2.Display record";
						cout<<"\n\t 3.Search record";
						cout<<"\n\t 4.Update record";
						cout<<"\n\t 5.Delete record";
						cout<<"\n\t 6.Logout";
						cout<<"\n\t----------------------------";
						cout<<"\n\t Enter your choice(1-6):";
						cin>>choice;
						cout<<"\n\t----------------------------";
						switch(choice)
						{
							case 1:
									obj.add();
									break;
							case 2:
									cout<<"\n\t----------------------------";
									cout<<"\n\t\t Inventary Management System**";
									cout<<"\n\t----------------------------";																		cout<<"\n\t"<<setiosflags(ios::left)<<setw(5)<<"pid"<<setw(20)<<"pname"<<setw(10)<<"pcost"<<setw(5)<<"pquty"<<setw(10)<<"ptotal";
									cout<<"\n\t----------------------------";
									obj.display();
									break;
							case 3:
									cout<<"\n\t Enter the id to search record:";
									cin>>id;
									obj.search(id);
									break;
							case 4:
									cout<<"\n\t Enter the id to update record:";
									cin>>id;
									obj.update(id);
									break;
							case 5:
									cout<<"\n\t Enter the id to delete record:";
									cin>>id;
									obj.Delete(id);
									break;
							case 6:
									exit(0);
									break;
							default:
									cout<<"\n\t Invalid admin user:";
									break;
						}
						cout<<"Do you want to continue in admin section(y/n) :";
						cin>>ch;
					}while(ch=='y'||ch=='Y');
				}
				else
				{
					cout<<"\n\t Invalid admin user credetails:";
				}
				break;
			case 2:
				cout<<"\n\t Enter user name:";
				cin>>user;
				cout<<"\n\t Enter user password:";
				cin>>pass;
				x=checkuser(user,pass,"user.txt");
				if(x==1)
				{
					do
					{
						system("clear");
						cout<<"\n\t ----------------------------";
						cout<<"\n\t Custmer menu";
						cout<<"\n\t----------------------------";
						cout<<"\n\t 1.Display record";
						cout<<"\n\t 2.Search record";
						cout<<"\n\t 3.Logout";
						cout<<"\n\t----------------------------";
						cout<<"\n\t Enter your choice(1-3):";
						cin>>choice;
						cout<<"\n\t----------------------------";
						switch(choice)
						{
							case 1:
									cout<<"\n\t----------------------------";
									cout<<"\n\t\t Inventary Management System**";
									cout<<"\n\t----------------------------";																			cout<<"\n\t"<<setiosflags(ios::left)<<setw(5)<<"pid"<<setw(20)<<"pname"<<setw(10)<<"pcost"<<setw(5)<<"pquty"<<setw(10)<<"ptotal";
									cout<<"\n\t----------------------------";
									obj.display();
									break;
							case 2:
									cout<<"\n\t Enter the id to search record:";
									cin>>id;
									obj.search(id);
									break;
							case 3:
									exit(0);
									break;
							default:
									cout<<"\n\t Invalid custmer:";
									break;
						}
						cout<<"Do you want to continue in custmer section(y/n) :";
						cin>>ch;
					}while(ch=='y'||ch=='Y');
				}
				else
				{
					cout<<"\n\t Invalid custmer credetails:";
				}
				break;
			case 3:
				exit(0);
				break;
			default:
				cout<<"\n\t Invalid choice:";
				break;
		}
		cout<<"Do you want to continue in login section(y/n) :";
		cin>>ch;
	}while(ch=='y'||ch=='Y');
	return 0;
}
