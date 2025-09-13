#include<bits/stdc++.h>
using namespace std;

void f(vector<int> &a,int l,int r,int &max1,int &max2){
	if(l==r){
		max1=a[r];
		max2=INT_MIN;
	}
	if(l+1==r){
		if (a[l]>a[r]){
            max1=a[l];
            max2=a[r];
        } else{
            max1=a[r];
            max2=a[l];
        }
	}
	if(l+1<r){
		int j=(l+r)/2;
		int m1,m2;
		int n1,n2;
		f(a,l,j,m1,m2);
		f(a,j+1,r,n1,n2);
		if (m1>n1) {
            max1=m1;
            max2=max(n1,m2);
        } else {
            max1=n1;
            max2=max(m1,n2);
        }
	}
}

int main(){
	int n;
	cin>>n;
	int max1,max2;
	vector<int> a(n);
	for(int i=0;i<n;i++){
		cin>>a[i];
	}
	f(a,0,n-1,max1,max2);
	cout<<max1<<endl;
	cout<<max2;
	return 0;
}

