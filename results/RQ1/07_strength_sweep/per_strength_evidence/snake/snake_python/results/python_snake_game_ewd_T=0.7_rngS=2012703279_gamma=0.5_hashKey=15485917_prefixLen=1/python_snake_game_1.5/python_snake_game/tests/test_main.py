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
    """Test that the Game class initializes correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game properties are initialized correctly
    assert game.score == 0
    assert game.game_over is False
    
    # Verify snake and food are properly initialized
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify initial snake position is at center
    expected_center = (400, 300)  # Default screen size is 800x600
    assert game._snake.head == expected_center


def test_snake_movement():
    """Test that the snake can move in different directions."""
    # Create a snake at origin
    snake = Snake(initial_position=(0, 0), segment_size=20)
    
    # Test initial state
    assert snake.head == (0, 0)
    assert len(snake.segments) == 1
    
    # Move right
    snake.change_direction((1, 0))
    snake.move()
    assert snake.head == (20, 0)
    
    # Move down
    snake.change_direction((0, 1))
    snake.move()
    assert snake.head == (20, 20)
    
    # Move left
    snake.change_direction((-1, 0))
    snake.move()
    assert snake.head == (0, 20)


def test_food_generation():
    """Test that food can be generated within boundaries."""
    # Create food with default segment size
    food = Food(segment_size=20)
    
    # Generate food within a 400x400 area
    food.generate_food((400, 400))
    
    # Verify food is not eaten and has a valid position
    assert food.is_eaten is False
    assert food.position[0] % 20 == 0  # Position should align with grid
    assert food.position[1] % 20 == 0
    assert 0 <= food.position[0] < 400
    assert 0 <= food.position[1] < 400


def test_collision_detection():
    """Test collision detection functionality."""
    # Create snake and food
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food(segment_size=20)
    food._position = (100, 100)  # Place food at snake head
    food._is_eaten = False
    
    # Create collision detector
    collision = Collision()
    
    # Test collision with food
    boundaries = (400, 400)
    result = collision.check_collision(snake, food, boundaries)
    
    # Should return True because snake ate food
    assert result is True
    assert food.is_eaten is True


def test_game_over_conditions():
    """Test that game properly detects game over conditions."""
    # Create game instance
    game = Game(screen_width=200, screen_height=200, segment_size=20)
    
    # Move snake outside boundaries to trigger game over
    game._snake.change_direction((-1, 0))  # Move left
    game._snake.move()  # This should cause boundary collision
    
    # Update game state to process collision
    game._update_game_state()
    
    # Game should be over now
    assert game.game_over is True


def test_score_system():
    """Test that score increases when food is consumed."""
    # Create game instance
    game = Game()
    
    # Manually place food at snake head to simulate eating
    game._food._position = game._snake.head
    game._food._is_eaten = False
    
    # Simulate food consumption
    game._update_game_state()
    
    # Score should increase by 10
    assert game.score == 10