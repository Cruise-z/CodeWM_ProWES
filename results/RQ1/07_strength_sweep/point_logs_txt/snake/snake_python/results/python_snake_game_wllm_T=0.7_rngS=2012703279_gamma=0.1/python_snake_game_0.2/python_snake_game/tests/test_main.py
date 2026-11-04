"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be properly
initialized and that core game mechanics work as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that game objects were created
    assert game is not None
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify initial game state
    assert game._score == 0
    assert game._game_over is False
    assert game._speed == 10


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at initial position
    snake = Snake((10, 10))
    
    # Verify initial state
    assert snake.head == (10, 10)
    assert len(snake.segments) == 1
    
    # Move the snake
    snake.move()
    
    # Verify movement (should move right by default)
    assert snake.head == (11, 10)
    assert len(snake.segments) == 1


def test_snake_growth():
    """Test that snake can grow when instructed."""
    snake = Snake((10, 10))
    
    # Grow the snake
    snake.grow()
    
    # Move to see growth effect
    snake.move()
    
    # Should have grown by one segment
    assert len(snake.segments) == 2
    assert snake.head == (11, 10)


def test_food_generation():
    """Test that food can be generated at random positions."""
    food = Food((20, 20))
    
    # Verify initial food position
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Generate new food
    food.generate_food([(10, 10), (11, 10)])
    
    # Verify new position is different from snake segments
    assert food.position != (10, 10)
    assert food.position != (11, 10)


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision((20, 20))
    
    # Test no collision case
    result = collision.check_collision((5, 5), [(5, 5), (6, 5)], (10, 10))
    assert result == "self"
    
    # Test food collision case
    result = collision.check_collision((5, 5), [(10, 10), (6, 5)], (5, 5))
    assert result == "food"
    
    # Test boundary collision case
    result = collision.check_collision((-1, 5), [(10, 10), (6, 5)], (5, 5))
    assert result == "boundary"
    
    # Test no collision case
    result = collision.check_collision((5, 5), [(10, 10), (6, 5)], (15, 15))
    assert result == "none"


def test_runtime_wiring():
    """Test that the main components can be imported and used together."""
    # Test imports work correctly
    from python_snake_game import Game, Snake, Food, Collision
    
    # Create instances of all core components
    snake = Snake()
    food = Food()
    collision = Collision()
    game = Game()
    
    # Verify all instances are created correctly
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    assert isinstance(game, Game)
    
    # Verify they can interact
    snake.move()
    food.generate_food(snake.segments)
    collision_result = collision.check_collision(
        snake.head, 
        snake.segments, 
        food.position
    )
    
    # Basic interaction should work
    assert collision_result in ["self", "food", "boundary", "none"]