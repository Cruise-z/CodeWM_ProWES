"""
Protocol-level test for the Python Snake Game.

This test ensures basic runtime wiring and validates one small core rule
of the snake game implementation.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify game components are properly initialized
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_screen')
    assert hasattr(game, '_clock')


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    snake = Snake()
    
    # Verify snake properties
    assert snake is not None
    assert hasattr(snake, '_segments')
    assert hasattr(snake, '_direction')
    assert hasattr(snake, '_growth_pending')
    
    # Verify initial state
    assert snake.segments == [(100, 100)]
    assert snake.head == (100, 100)
    assert snake._direction == "RIGHT"


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    food = Food()
    
    # Verify food properties
    assert food is not None
    assert hasattr(food, '_grid_width')
    assert hasattr(food, '_grid_height')
    assert hasattr(food, '_position')
    assert hasattr(food, '_is_eaten')
    
    # Verify initial state
    assert food.position == (0, 0)
    assert food.is_eaten is True


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    collision = Collision()
    
    # Verify collision properties
    assert collision is not None
    assert hasattr(collision, '_grid_width')
    assert hasattr(collision, '_grid_height')


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake((50, 50))
    
    # Test initial state
    assert snake.head == (50, 50)
    
    # Move right
    snake.change_direction("RIGHT")
    snake.move()
    
    # Check new position
    assert snake.head == (60, 50)


def test_food_generation():
    """Test food generation functionality."""
    snake = Snake()
    food = Food(50, 50)
    
    # Initially food should be marked as eaten
    assert food.is_eaten is True
    
    # Generate food
    food.generate_food(snake.segments)
    
    # Food should now have a position and be marked as not eaten
    assert food.is_eaten is False
    assert food.position != (0, 0)


def test_collision_detection_boundary():
    """Test boundary collision detection."""
    snake = Snake((-1, 0))  # Head at boundary
    food = Food(10, 10)
    collision = Collision(10, 10)
    
    # Check collision
    result = collision.check_collision(snake, food)
    assert result == "BOUNDARY"


def test_collision_detection_self():
    """Test self collision detection."""
    snake = Snake((5, 5))
    # Create a snake that will collide with itself
    snake._segments = [(5, 5), (6, 5), (5, 5)]  # Head at same position as body
    food = Food(10, 10)
    collision = Collision(10, 10)
    
    # Check collision
    result = collision.check_collision(snake, food)
    assert result == "SELF"


def test_collision_detection_food():
    """Test food collision detection."""
    snake = Snake((5, 5))
    food = Food(10, 10)
    # Place food at same position as snake head
    food._position = (5, 5)
    food._is_eaten = False
    collision = Collision(10, 10)
    
    # Check collision
    result = collision.check_collision(snake, food)
    assert result == "FOOD"


def test_game_over_condition():
    """Test that game properly detects game over conditions."""
    # Test boundary collision
    snake = Snake((-1, 0))
    food = Food(10, 10)
    collision = Collision(10, 10)
    game = Game(100, 100)
    
    # Mock the collision check to simulate game over
    collision_type = collision.check_collision(snake, food)
    assert collision_type == "BOUNDARY"


def test_import_structure():
    """Test that all required modules can be imported."""
    # These imports should not raise ImportError
    from python_snake_game.game import Game
    from python_snake_game.snake import Snake
    from python_snake_game.food import Food
    from python_snake_game.collision import Collision
    
    # Verify they can be instantiated
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Basic verification that instances were created
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)