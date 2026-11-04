"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the game initializes correctly."""
    # Create a game instance
    game = Game()
    
    # Verify game components are initialized
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake instance
    snake = Snake((10, 10))
    
    # Verify initial state
    assert snake.head == (10, 10)
    assert len(snake.segments) == 1
    
    # Move the snake
    snake.move()
    
    # Verify movement
    assert snake.head == (11, 10)  # Moving right by default


def test_food_generation():
    """Test food generation functionality."""
    # Create a food instance
    food = Food((20, 20), 20)
    
    # Verify initial position
    assert food.position is not None
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    
    # Position should have changed
    assert food.position != old_position


def test_collision_detection():
    """Test collision detection functionality."""
    # Create collision detector
    collision = Collision((20, 20), 20)
    
    # Create a snake and food for testing
    snake = Snake((5, 5))
    food = Food((20, 20), 20)
    
    # Set food position to match snake head
    food._position = (5, 5)
    
    # Check collision with food
    assert collision.check_collision_with_food(snake, food) is True
    
    # Check collision with walls (snake at boundary)
    snake_boundary = Snake((0, 5))
    assert collision.check_collision_with_walls(snake_boundary) is True
    
    # Check collision with self (simple case)
    snake_self = Snake((5, 5))
    snake_self.grow()
    snake_self.move()
    assert collision.check_collision_with_self(snake_self) is False


def test_runtime_wiring():
    """Test that the main components can be imported and used together."""
    # This test ensures that the modules can be imported and used in the expected way
    
    # Import all required modules
    from python_snake_game import Game, Snake, Food, Collision
    
    # Create instances
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify they are all properly instantiated
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Test basic interaction
    assert snake.head == (100, 100)  # Default initial position
    snake.change_direction((0, -1))  # Move up
    snake.move()
    assert snake.head == (100, 90)  # Should have moved up by 10 pixels