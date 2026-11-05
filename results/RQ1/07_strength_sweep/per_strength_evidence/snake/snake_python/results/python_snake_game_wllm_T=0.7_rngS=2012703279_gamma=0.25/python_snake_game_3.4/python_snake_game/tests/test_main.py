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
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    
    # Verify snake was initialized
    assert isinstance(game._snake, Snake)
    
    # Verify food was initialized
    assert isinstance(game._food, Food)
    
    # Verify collision detector was initialized
    assert isinstance(game._collision, Collision)
    
    # Clean up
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
    
    # Verify snake moved
    assert snake.head == (110, 100)
    
    # Move snake down
    snake.change_direction((0, 10))
    snake.move()
    
    # Verify snake moved down
    assert snake.head == (110, 110)
    
    # Clean up
    pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create food with default parameters
    food = Food()
    
    # Verify food was initialized
    assert food is not None
    assert hasattr(food, '_position')
    
    # Store initial position
    initial_position = food.position
    
    # Generate new food
    food.generate_food()
    
    # Verify food position changed
    assert food.position != initial_position
    
    # Clean up
    pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create game components
    snake = Snake((5, 5))
    food = Food((10, 10), 10)
    collision = Collision((10, 10), 10)
    
    # Test collision with food (should be true when snake head matches food position)
    food._position = (5, 5)  # Set food to same position as snake head
    assert collision.check_collision_with_food(snake, food) == True
    
    # Test collision with food (should be false when snake head differs from food position)
    food._position = (10, 10)  # Set food to different position
    assert collision.check_collision_with_food(snake, food) == False
    
    # Test collision with walls (snake head at boundary)
    snake = Snake((0, 5))  # Head at left boundary
    assert collision.check_collision_with_walls(snake) == True
    
    # Test collision with walls (snake head inside boundary)
    snake = Snake((5, 5))  # Head inside boundary
    assert collision.check_collision_with_walls(snake) == False
    
    # Clean up
    pygame.quit()


def test_game_integration():
    """Test integration of core components in a minimal game scenario."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a minimal game instance
    game = Game((100, 100), (5, 5), 10)
    
    # Verify core components are properly linked
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify snake starts with one segment
    assert len(game._snake.segments) == 1
    
    # Verify snake starts moving right
    assert game._snake._direction == (10, 0)
    
    # Verify food position is set
    assert game._food.position is not None
    
    # Verify score starts at zero
    assert game._score == 0
    
    # Clean up
    pygame.quit()