"""
Protocol-level test for the Python Snake Game.

This test ensures basic runtime wiring and validates one small core rule
as required by the project specification.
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
    assert isinstance(game, Game)
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert game._cell_size == 20
    assert game._fps == 10
    assert game._score == 0
    assert not game._game_over


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake((10, 10))
    
    # Verify initial state
    assert snake.head == (10, 10)
    assert len(snake.segments) == 1
    
    # Move right
    snake.change_direction("RIGHT")
    snake.move()
    
    # Verify movement
    assert snake.head == (11, 10)
    assert len(snake.segments) == 1
    
    # Move down
    snake.change_direction("DOWN")
    snake.move()
    
    # Verify movement
    assert snake.head == (11, 11)
    assert len(snake.segments) == 1


def test_food_generation():
    """Test food generation functionality."""
    food = Food(20, 15)
    
    # Verify initial position
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert 0 <= food.position[0] < 20
    assert 0 <= food.position[1] < 15
    
    # Generate new food
    old_position = food.position
    food.generate_food([(0, 0)])
    
    # Verify new position is different
    assert food.position != old_position
    assert 0 <= food.position[0] < 20
    assert 0 <= food.position[1] < 15


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision(20, 15)
    snake = Snake((5, 5))
    food = Food(20, 15)
    
    # Set food position to match snake head
    food._position = (5, 5)
    
    # Check collision with food
    assert collision.check_collision(snake, food) == True
    
    # Check boundary collision (should be false initially)
    assert collision.check_boundary_collision(snake) == False
    
    # Check self collision (should be false initially)
    assert collision.check_self_collision(snake) == False
    
    # Create a snake that will collide with itself
    snake_long = Snake((10, 10))
    snake_long.change_direction("RIGHT")
    snake_long.move()  # Head moves to (11, 10)
    snake_long.change_direction("DOWN")
    snake_long.move()  # Head moves to (11, 11)
    snake_long.change_direction("LEFT")
    snake_long.move()  # Head moves to (10, 11)
    snake_long.change_direction("UP")
    snake_long.move()  # Head moves to (10, 10) - this should cause self collision
    
    # Verify self collision
    assert collision.check_self_collision(snake_long) == True


def test_game_integration():
    """Test integration of core components in the game."""
    # Test that all required modules can be imported and used
    from python_snake_game import Game, Snake, Food, Collision
    
    # Verify imports work
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test creating instances
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify they're all instances of their respective classes
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Verify basic game functionality
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, 'run_game')
    assert hasattr(game, 'score')