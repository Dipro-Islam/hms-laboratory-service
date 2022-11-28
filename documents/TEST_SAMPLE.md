# Test Sample Api Documentation

## Test Sample

POST/PUT\
`/test-sample-setup`

response body

######  
```
ApiResponseTestSampleSetupDto{
data	TestSampleSetupDto{
id	string
sampleName	string
testItemList	[...]
patientTestDetailList	[...]
sampleCollectionList	[...]
enabled	boolean
}
apiResponseCode	string
httpStatusCode	integer($int32)
status	boolean
message	string
}
```

DELETE\
`/test-sample-setup`\
request param `id`

GET\
`/test-sample-setup`\
request param `id`

response body

```
ApiResponseTestSampleSetupDto{
data	TestSampleSetupDto{
id	string
sampleName	string
testItemList	[...]
patientTestDetailList	[...]
sampleCollectionList	[...]
enabled	boolean
}
apiResponseCode	string
httpStatusCode	integer($int32)
status	boolean
message	string
}
```

GET (ALL)\
`/test-sample-setup/all`

response body

```
ApiResponseListTestSampleSetupDto{
data	[TestSampleSetupDto{
id	string
sampleName	string
testItemList	[...]
patientTestDetailList	[...]
sampleCollectionList	[...]
enabled	boolean
}]
apiResponseCode	string
httpStatusCode	integer($int32)
status	boolean
message	string
}
```

SEARCH\
method post\
`/test-sample-setup/search`

Request Body

```
TestSampleSearchDto{
searchTerm	string
page	integer($int32)
size	integer($int32)
offset	integer($int32)
sampleName	string
}
```