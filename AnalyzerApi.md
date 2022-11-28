# Analyzer Setup Api Documentation

## Analyzer

POST/PUT\
`/analyzer`

response body

######  

```
AnalyzerDto {
searchTerm	string
page	integer($int32)
size	integer($int32)
offset	integer($int32)
id	string
analyzerUid	string
analyzerName	string
lisInterface	integer($int32)
analyzerAttributeList	[...]
}
```

DELETE\
`/analyzer`\
request param `id`

GET\
`/analyzer`\
request param `id`

response body

```
ApiResponseAnalyzerDto {
data	AnalyzerDto{
searchTerm	string
page	integer($int32)
size	integer($int32)
offset	integer($int32)
id	string
analyzerUid	string
analyzerName	string
lisInterface	integer($int32)
analyzerAttributeList	[AnalyzerAttributeDto{...}]
}
apiResponseCode	string
httpStatusCode	integer($int32)
status	boolean
message	string
}
```

GET (ALL)\
`/analyzer/all`

response body

```
ApiResponseListAnalyzerDto{
data	[AnalyzerDto{
searchTerm	string
page	integer($int32)
size	integer($int32)
offset	integer($int32)
id	string
analyzerUid	string
analyzerName	string
lisInterface	integer($int32)
analyzerAttributeList	[...]
}]
apiResponseCode	string
httpStatusCode	integer($int32)
status	boolean
message	string
}
```

SEARCH\
method post\
`/analyzer/search`

Request Body

```
AnalyzerDto {
searchTerm	string
page	integer($int32)
size	integer($int32)
offset	integer($int32)
id	string
analyzerUid	string
analyzerName	string
lisInterface	integer($int32)
analyzerAttributeList	[...]
}
```
