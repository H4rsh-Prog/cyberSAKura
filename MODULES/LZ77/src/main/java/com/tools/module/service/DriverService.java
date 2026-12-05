package com.tools.module.service;

import java.util.ArrayList;
import java.util.function.Function;

import com.tools.module.model.ByteArrayWrapper;
import com.tools.module.model.LZDTO;

public class DriverService {
	final DictionaryService dictionaryService;
	final CompressionService compressor;
	final DecompressionService decompressor;

	DriverService(DecompressionService decompressor, CompressionService compressor, DictionaryService dictionaryService) {
		this.decompressor = decompressor;
		this.compressor = compressor;
		this.dictionaryService = dictionaryService;
	}
	
	public LZDTO compressSinglePhase(byte[] data) {
		ArrayList<byte[]> dictionary = (ArrayList<byte[]>) this.dictionaryService.createDictionaryDAC(data).stream().map(new Function<ByteArrayWrapper, byte[]>() {
			@Override
			public byte[] apply(ByteArrayWrapper t) {
				return t.getData();
			}
		}).toList();
		return this.compressor.compressData(dictionary, data);
	}
	
	public byte[] decompressSinglePhase(LZDTO compressedData) {
		return this.decompressor.decompressData(compressedData);
	}
}
