# Analyzer Attribute  Setup Api Documentation

POST/PUT\
`/test-sample-container-setup`

request body

```
TestSampleContainerDto{
id	string
sampleContainerName	string
testItemList	[...]
patientTestDetailList	[...]
sampleCollectionList	[...]
enabled	boolean
}
```

response body

```
ApiResponseTestSampleContainerDto{
data	TestSampleContainerDto{
id	string
sampleContainerName	string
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
`/test-sample-container-setup`\
request param `id`

GET\
`/test-sample-container-setup`\
request param `id`

response body

```
ApiResponseTestSampleContainerDto{
data	TestSampleContainerDto {
id	string
sampleContainerName	string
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
`/test-sample-container-setup/all`

response body

```
ApiResponseListTestSampleContainerDto{
data	[TestSampleContainerDto{
id	string
sampleContainerName	string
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
`/test-sample-container-setup/search`

Request Body

```
TestSampleContainerSearchDto{
searchTerm	string
page	integer($int32)
size	integer($int32)
offset	integer($int32)
sampleContainerName	string
}
```
