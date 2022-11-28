# Room Api Documentation

## Room

POST/PUT\
`/room`

response body

######  
```
RoomDto{
isDefault	boolean
enabled	boolean
id	string
departmentId	string
departmentName	string
roomId	string
roomName	string
roomCapacity	string
genderId	string
genderName	string
}
```

DELETE\
`/room`\
request param `id`

GET\
`/room`\
request param `id`

response body

```
ApiResponseRoomProjection{
data	RoomProjection{
isDefault	boolean
enabled	boolean
id	string
departmentId	string
departmentName	string
roomId	string
roomName	string
roomCapacity	string
genderId	string
genderName	string
}
apiResponseCode	string
httpStatusCode	integer($int32)
status	boolean
message	string
}
```

GET (ALL)\
`/room/page`

response body

```
RoomSearchDto{
searchTerm	string
page	integer($int32)
size	integer($int32)
offset	integer($int32)
departmentId	string
genderId	string
globalSearch	string
}
```

SEARCH\
method post\
`/room/search`

Request Body

```
GlobalTextSearchDto{
searchTerm	string
page	integer($int32)
size	integer($int32)
offset	integer($int32)
globalText	string
}
```