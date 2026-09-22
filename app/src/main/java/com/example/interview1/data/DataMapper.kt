package com.example.interview1.data

import com.example.interview1.core.domain.Mapper
import com.example.interview1.domain.DomainModel
import javax.inject.Inject

class DataMapper @Inject constructor() : Mapper<ItemDto, DomainModel> {
    override suspend fun map(input: ItemDto): DomainModel =
        // input.list.OrEmpty.mapNotNull
        DomainModel(
            id = input.id ?: 0,
            name = input.name?.toString().orEmpty()
        )
}