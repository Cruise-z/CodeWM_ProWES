"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the project protocol.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the game can be instantiated and run without errors."""
    # Initialize pygame before creating game instance
    pygame.init()
    
    # Test that we can create a game instance
    game = Game()
    
    # Verify that game components are properly initialized
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert game.score == 0
    assert game.game_over is False
    
    # Test that the game can be restarted
    original_snake = game.snake
    original_food = game.food
    game.__init__(800, 600, 20)
    
    # Verify that components are reinitialized
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert game.snake is not original_snake
    assert game.food is not original_food
    
    pygame.quit()


def test_core_rule_basic_movement():
    """Test a basic core rule: snake movement functionality."""
    # Initialize pygame
    pygame.init()
    
    # Create a simple snake at origin
    snake = Snake((0, 0), 20)
    
    # Test initial state
    assert snake.head == (0, 0)
    assert len(snake.segments) == 1
    
    # Move right
    snake.change_direction((1, 0))
    snake.move((800, 600))
    
    # After moving right, head should be at (20, 0)
    assert snake.head == (20, 0)
    assert len(snake.segments) == 1  # No growth yet
    
    # Move up
    snake.change_direction((0, -1))
    snake.move((800, 600))
    
    # After moving up, head should be at (20, -20)
    assert snake.head == (20, -20)
    
    pygame.quit()


def test_core_rule_food_generation():
    """Test a basic core rule: food generation does not overlap with snake."""
    # Initialize pygame
    pygame.init()
    
    # Create a snake and food
    snake = Snake((0, 0), 20)
    food = Food(20)
    
    # Generate food for the first time
    food.generate_food((800, 600), snake.segments)
    
    # Verify food was generated
    assert not food.is_eaten()
    assert food.position != (0, 0)  # Should not be at snake's initial position
    
    # Create a snake with a segment at food position
    snake_with_food_collision = Snake((0, 0), 20)
    snake_with_food_collision._segments = [(0, 0), (20, 0)]  # Two segments
    
    # Generate food that should avoid the snake
    food.generate_food((800, 600), snake_with_food_collision.segments)
    
    # Verify food position does not collide with snake
    assert food.position not in snake_with_food_collision.segments
    
    pygame.quit()


def test_core_rule_collision_detection():
    """Test a basic core rule: collision detection works correctly."""
    # Initialize pygame
    pygame.init()
    
    # Create a snake and food
    snake = Snake((0, 0), 20)
    food = Food(20)
    
    # Test self collision - snake with only head should not collide with itself
    assert not Collision.check_self_collision(snake.segments)
    
    # Add a segment to snake
    snake._segments.append((20, 0))
    
    # Test self collision - head at (0,0) colliding with body segment at (20,0) - should be false
    assert not Collision.check_self_collision(snake.segments)
    
    # Create snake where head collides with body
    snake_self_collision = Snake((0, 0), 20)
    snake_self_collision._segments = [(0, 0), (20, 0), (0, 0)]  # Head collides with last segment
    
    # Test self collision - head at (0,0) collides with body segment at (0,0) - should be true
    assert Collision.check_self_collision(snake_self_collision.segments)
    
    # Test food collision - head at (0,0) with food at (0,0) - should be true
    food._position = (0, 0)
    food._is_eaten = False
    assert Collision.check_food_collision(snake.head, food.position, 20)
    
    # Test food collision - head at (0,0) with food at (20,0) - should be false
    food._position = (20, 0)
    assert not Collision.check_food_collision(snake.head, food.position, 20)
    
    pygame.quit()