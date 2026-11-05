"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the specified protocol.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the game initializes correctly."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game components were created
    assert game is not None
    assert isinstance(game, Game)
    
    # Verify snake component
    assert hasattr(game, '_snake')
    assert isinstance(game._snake, Snake)
    
    # Verify food component
    assert hasattr(game, '_food')
    assert isinstance(game._food, Food)
    
    # Verify collision component
    assert hasattr(game, '_collision')
    assert isinstance(game._collision, Collision)
    
    # Verify game state
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')
    
    # Cleanup
    pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a snake at initial position
    snake = Snake((100, 100))
    
    # Verify initial state
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1
    
    # Move snake right
    snake.change_direction((10, 0))
    snake.move()
    
    # Verify movement
    assert snake.head == (110, 100)
    assert len(snake.segments) == 1
    
    # Move snake down
    snake.change_direction((0, 10))
    snake.move()
    
    # Verify movement
    assert snake.head == (110, 110)
    assert len(snake.segments) == 1
    
    # Grow snake
    snake.grow()
    snake.move()
    
    # Verify growth
    assert len(snake.segments) == 2
    assert snake.head == (110, 120)
    
    # Cleanup
    pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create food with default settings
    food = Food()
    
    # Verify initial position
    assert food.position is not None
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    
    # Verify new position was generated
    assert food.position is not None
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    # Note: Position might be the same due to randomness, but we verify it's a valid position
    
    # Cleanup
    pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create components for testing
    snake = Snake((10, 10))
    food = Food()
    collision = Collision()
    
    # Set food position to match snake head
    food._position = (10, 10)
    
    # Test collision detection
    assert collision.check_collision(snake, food) == True
    
    # Test wall collision (snake at boundary)
    snake = Snake((-1, 10))  # Head at negative x coordinate
    assert collision.check_wall_collision(snake) == True
    
    # Test self collision (snake with one segment)
    snake = Snake((10, 10))
    assert collision.check_self_collision(snake) == False
    
    # Cleanup
    pygame.quit()


def test_game_over_conditions():
    """Test game over conditions."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a game instance
    game = Game()
    
    # Test game over state initially
    assert game.is_game_over() == False
    
    # Test score
    assert game.get_score() == 0
    
    # Cleanup
    pygame.quit()