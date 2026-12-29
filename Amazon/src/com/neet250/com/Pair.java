package com.neet250.com;

import java.util.Objects;

public class Pair {

	int r, c;
	
	public Pair(int r, int c) {
		this.r = r;
		this.c = c;
	}
	
	@Override
	public boolean equals(Object obj) {
		if(this == obj) return true;
		if(!(obj instanceof Pair)) return false;
		Pair p = (Pair)obj;
		return r == p.r && c == p.c;
	}
	@Override
	public int hashCode() {return Objects.hash(r, c);}
}
