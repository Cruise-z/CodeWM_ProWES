"""
Protocol-level test for the Snake game.

This test ensures basic runtime wiring and one small core rule are working correctly.
It focuses on the integration between the main components without relying on UI elements.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game(grid_width=10, grid_height=10, cell_size=20)
    
    assert game.score == 0
    assert game.game_over is False
    assert game._grid_width == 10
    assert game._grid_height == 10
    assert game._cell_size == 20


def test_snake_initialization():
    """Test that the Snake object initializes with correct default values."""
    snake = Snake()
    
    assert snake.segments == [(10, 10)]
    assert snake.head == (10, 10)
    assert snake._direction == (1, 0)  # Right direction by default


def test_food_initialization():
    """Test that the Food object initializes correctly."""
    food = Food(grid_width=20, grid_height=15)
    
    # Position should be within grid bounds
    assert 0 <= food.position[0] < 20
    assert 0 <= food.position[1] < 15


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create test objects
    snake = Snake(initial_position=(5, 5))
    food = Food(grid_width=10, grid_height=10)
    
    # Test self-collision detection when snake hasn't moved yet
    collision = Collision()
    result = collision.check_collision(snake, food, 10, 10)
    
    assert result['snake_self_collision'] is False
    assert result['food_consumption'] is False
    assert result['boundary_collision'] is False


def test_snake_movement():
    """Test that snake moves in the correct direction."""
    snake = Snake(initial_position=(5, 5))
    
    # Store initial position
    initial_head = snake.head
    
    # Move snake
    snake.move()
    
    # Check that head has moved one step right (default direction)
    expected_new_head = (initial_head[0] + 1, initial_head[1])
    assert snake.head == expected_new_head


def test_snake_growth():
    """Test that snake grows when instructed to."""
    snake = Snake(initial_position=(5, 5))
    
    # Store initial segments
    initial_segments = snake.segments.copy()
    
    # Grow snake
    snake.grow()
    
    # Check that snake has one more segment
    assert len(snake.segments) == len(initial_segments) + 1
    assert snake.segments[-1] == initial_segments[-1]  # Tail should be duplicated


def test_food_generation():
    """Test that food can be generated at a new position."""
    snake = Snake(initial_position=(5, 5))
    food = Food(grid_width=10, grid_height=10)
    
    # Store initial food position
    initial_position = food.position
    
    # Generate new food avoiding snake segments
    food.generate_food(snake.segments)
    
    # Check that food position changed
    assert food.position != initial_position
    
    # Check that food is not on snake segments
    assert food.position not in snake.segments


def test_boundary_collision():
    """Test boundary collision detection."""
    # Create snake at boundary
    snake = Snake(initial_position=(0, 5))  # At left boundary
    food = Food(grid_width=10, grid_height=10)
    
    collision = Collision()
    result = collision.check_collision(snake, food, 10, 10)
    
    assert result['boundary_collision'] is True


def test_food_consumption():
    """Test food consumption detection."""
    # Place snake at food position
    snake = Snake(initial_position=(3, 3))
    food = Food(grid_width=10, grid_height=10)
    food._position = (3, 3)  # Put food at same position as snake head
    
    collision = Collision()
    result = collision.check_collision(snake, food, 10, 10)
    
    assert result['food_consumption'] is True


def test_game_integration():
    """Test basic integration of core components in a game instance."""
    game = Game(grid_width=10, grid_height=10, cell_size=20)
    
    # Verify components were created
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify initial state
    assert game.score == 0
    assert game.game_over is False
    assert len(game._snake.segments) == 1
    assert game._snake.head == (10, 10)
    
    # Verify food is positioned within bounds
    assert 0 <= game._food.position[0] < 10
    assert 0 <= game._food.position[1] < 10


def test_main_function_exists():
    """Test that main function exists and can be imported."""
    from Main import main
    assert callable(main)