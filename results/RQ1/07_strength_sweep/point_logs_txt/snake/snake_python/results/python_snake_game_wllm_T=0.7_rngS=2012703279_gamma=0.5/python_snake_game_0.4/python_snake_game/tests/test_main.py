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
    """Test that the game initializes correctly."""
    # Initialize Pygame
    pygame.init()
    
    # Create a game instance
    game = Game()
    
    # Verify game state
    assert game.score == 0
    assert game.game_over is False
    
    # Verify game entities
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Clean up
    pygame.quit()


def test_snake_movement():
    """Test that the snake can move in different directions."""
    # Initialize Pygame
    pygame.init()
    
    # Create a snake instance
    snake = Snake((100, 100))
    
    # Test initial state
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1
    
    # Move the snake
    snake.move()
    
    # Check that snake moved right (default direction)
    assert snake.head == (101, 100)
    
    # Change direction and move
    snake.change_direction((0, -1))  # Up
    snake.move()
    assert snake.head == (101, 99)
    
    # Clean up
    pygame.quit()


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Initialize Pygame
    pygame.init()
    
    # Create food instance
    food = Food((20, 20))
    
    # Create a snake to test against
    snake = Snake((100, 100))
    
    # Generate food
    food.generate_food(snake.segments)
    
    # Check that food was generated
    assert food.position is not None
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Clean up
    pygame.quit()


def test_collision_detection():
    """Test that collision detection works correctly."""
    # Initialize Pygame
    pygame.init()
    
    # Create collision detector
    collision = Collision((20, 20))
    
    # Create a snake
    snake = Snake((10, 10))
    
    # Test no collision case
    result = collision.check_collision(snake.head, snake.segments)
    assert result is False
    
    # Test wall collision
    snake_wall = Snake((-1, 10))  # Head outside left boundary
    result = collision.check_collision(snake_wall.head, snake_wall.segments)
    assert result is True
    
    # Test self collision (by creating a snake with overlapping segments)
    snake_self = Snake((10, 10))
    snake_self._segments = [(10, 10), (11, 10), (10, 10)]  # Head overlaps with tail
    result = collision.check_collision(snake_self.head, snake_self.segments)
    assert result is True
    
    # Clean up
    pygame.quit()


def test_game_integration():
    """Test integration of core components in a simple game scenario."""
    # Initialize Pygame
    pygame.init()
    
    # Create a game instance
    game = Game()
    
    # Verify initial state
    assert game.score == 0
    assert game.game_over is False
    assert len(game.snake.segments) == 1
    
    # Simulate one move
    original_head = game.snake.head
    game.snake.move()
    new_head = game.snake.head
    
    # Check that snake moved
    assert new_head != original_head
    
    # Check that food exists
    assert game.food.position is not None
    
    # Check that collision detector exists
    assert isinstance(game.collision, Collision)
    
    # Clean up
    pygame.quit()