"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that Game can be initialized with default parameters."""
    game = Game()
    
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')


def test_snake_initialization():
    """Test that Snake can be initialized with default parameters."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    assert snake.head == initial_pos
    assert len(snake.body) == 1
    assert snake.direction == (1, 0)  # Default direction is right


def test_food_initialization():
    """Test that Food can be initialized with default parameters."""
    grid_width = 40
    grid_height = 30
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    assert food.position is not None
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_initialization():
    """Test that Collision can be initialized with default parameters."""
    grid_width = 40
    grid_height = 30
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    assert collision is not None


def test_snake_movement():
    """Test that Snake moves correctly in the default direction."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    # Store initial head position
    old_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Head should have moved right by segment_size
    expected_new_head = (old_head[0] + snake.get_segment_size(), old_head[1])
    assert snake.head == expected_new_head


def test_snake_growth():
    """Test that Snake grows when grow() is called."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    initial_length = len(snake.body)
    
    # Grow the snake
    snake.grow()
    
    # Length should increase by 1
    assert len(snake.body) == initial_length + 1


def test_food_generation_not_colliding_with_snake():
    """Test that Food generates a position not colliding with snake."""
    grid_width = 40
    grid_height = 30
    segment_size = 20
    
    # Create a snake at position (0, 0)
    snake = Snake((0, 0), segment_size)
    snake.grow()  # Make it longer to ensure collision check works
    
    # Create food
    food = Food(grid_width, grid_height, segment_size)
    
    # Generate new food that avoids snake
    food.generate_food(snake.body)
    
    # The generated food position should not be in snake body
    assert food.position not in snake.body


def test_wall_collision_detection():
    """Test that Collision correctly detects wall collisions."""
    grid_width = 40
    grid_height = 30
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Test position inside bounds - should not collide
    inside_position = (100, 100)
    assert not collision.check_wall_collision(inside_position)
    
    # Test position outside left boundary - should collide
    outside_left = (-10, 100)
    assert collision.check_wall_collision(outside_left)
    
    # Test position outside top boundary - should collide
    outside_top = (100, -10)
    assert collision.check_wall_collision(outside_top)
    
    # Test position outside right boundary - should collide
    outside_right = (grid_width * segment_size, 100)
    assert collision.check_wall_collision(outside_right)
    
    # Test position outside bottom boundary - should collide
    outside_bottom = (100, grid_height * segment_size)
    assert collision.check_wall_collision(outside_bottom)


def test_self_collision_detection():
    """Test that Collision correctly detects self-collisions."""
    grid_width = 40
    grid_height = 30
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Create a simple snake body
    snake_body = [(100, 100), (80, 100), (60, 100)]
    
    # Test position not colliding with snake body
    not_colliding = (200, 200)
    assert not collision.check_self_collision(snake_body)
    
    # Test position colliding with snake body (head)
    colliding_head = (100, 100)
    assert collision.check_self_collision(snake_body)
    
    # Test position colliding with snake body (middle segment)
    colliding_middle = (80, 100)
    assert collision.check_self_collision(snake_body)


def test_food_collision_detection():
    """Test that Collision correctly detects food collisions."""
    grid_width = 40
    grid_height = 30
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Create a snake head position
    snake_head = (100, 100)
    
    # Create food position at same location
    food_position = (100, 100)
    assert collision.check_food_collision(snake_head, food_position)
    
    # Create food position at different location
    different_food_position = (200, 200)
    assert not collision.check_food_collision(snake_head, different_food_position)


def test_game_run_method_signature():
    """Test that Game.run_game() method exists and can be called."""
    game = Game()
    
    # Should not raise exception when called
    # We're not actually running the game loop here
    assert callable(getattr(game, 'run_game', None))


def test_module_imports():
    """Test that all required modules can be imported successfully."""
    try:
        from python_snake_game.game import Game
        from python_snake_game.snake import Snake
        from python_snake_game.food import Food
        from python_snake_game.collision import Collision
        assert True  # If we reach here, imports succeeded
    except ImportError as e:
        pytest.fail(f"Failed to import required modules: {e}")


def test_game_state_initialization():
    """Test that Game initializes with correct initial state."""
    game = Game()
    
    assert game._game_over == False
    assert game._score == 0
    assert game._snake is not None
    assert game._food is not None
    assert game._collision is not None


def test_snake_direction_change():
    """Test that Snake correctly changes direction."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake.direction == (0, -1)
    
    # Change direction to left
    snake.change_direction((-1, 0))
    assert snake.direction == (-1, 0)
    
    # Try to reverse direction (should not change)
    snake.change_direction((1, 0))
    assert snake.direction == (-1, 0)  # Should remain left


def test_snake_body_property():
    """Test that Snake.body property returns correct copy of body."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    # Get body through property
    body_copy = snake.body
    
    # Modify the returned list
    body_copy.append((200, 200))
    
    # Original body should not be affected
    assert (200, 200) not in snake.body


def test_food_position_property():
    """Test that Food.position property returns correct position."""
    grid_width = 40
    grid_height = 30
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Position should be a tuple with two integers
    pos = food.position
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert all(isinstance(coord, int) for coord in pos)