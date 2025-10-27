package com.sky.service;

import com.sky.entity.AddressBook;
import java.util.List;

public interface AddressBookService {

    /**
     * 住所情報リストを検索
     * @param addressBook
     * @return
     */
    List<AddressBook> list(AddressBook addressBook);

    /**
     * 住所情報追加
     * @param addressBook
     */
    void save(AddressBook addressBook);

    /**
     * idで住所情報を検索
     * @param id
     * @return
     */
    AddressBook getById(Long id);

    /**
     * 住所情報編集
     * @param addressBook
     */
    void update(AddressBook addressBook);

    /**
     * デフォルト住所情報設定
     */
    void setDefault(AddressBook addressBook);

    /**
     * 住所情報削除
     * @param id
     */
    void deleteById(Long id);

}
