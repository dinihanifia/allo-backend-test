package com.allobank.finance.fetcher;

public interface IDRDataFetcher {
    String getType();
    Object fetch();
}