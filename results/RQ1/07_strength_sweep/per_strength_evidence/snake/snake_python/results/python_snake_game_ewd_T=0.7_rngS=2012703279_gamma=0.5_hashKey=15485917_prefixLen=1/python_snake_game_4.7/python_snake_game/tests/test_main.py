"""
Protocol test for the Python Snake Game.

This test file ensures that the basic runtime wiring and core game rules work correctly.
It tests the integration between the game components without requiring a graphical environment.
"""

import pygame
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game(800, 600, 20)
    
    assert game is not None
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._grid_size == 20
    assert game._game_over is False
    assert game._score == 0


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    snake = Snake((100, 100), 3)
    
    assert snake is not None
    assert len(snake.body) == 3
    assert snake.head == (100, 100)


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(800, 600, 20)
    
    assert food is not None
    assert food.position is not None


def test_collision_with_walls():
    """Test wall collision detection."""
    # Test collision with left wall
    assert Collision.check_collision_with_walls((0, 100), 800, 600, 20) is True
    
    # Test collision with top wall
    assert Collision.check_collision_with_walls((100, 0), 800, 600, 20) is True
    
    # Test collision with right wall
    assert Collision.check_collision_with_walls((800, 100), 800, 600, 20) is True
    
    # Test collision with bottom wall
    assert Collision.check_collision_with_walls((100, 600), 800, 600, 20) is True
    
    # Test no collision
    assert Collision.check_collision_with_walls((100, 100), 800, 600, 20) is False


def test_collision_with_food():
    """Test food collision detection."""
    # Test collision
    assert Collision.check_collision_with_food((100, 100), (100, 100)) is True
    
    # Test no collision
    assert Collision.check_collision_with_food((100, 100), (200, 200)) is False


def test_collision_with_self():
    """Test self collision detection."""
    # Test no collision (empty body)
    assert Collision.check_collision_with_self([]) is False
    
    # Test no collision (single segment)
    assert Collision.check_collision_with_self([(100, 100)]) is False
    
    # Test no collision (two segments, different positions)
    assert Collision.check_collision_with_self([(100, 100), (120, 100)]) is False
    
    # Test collision (head overlapping with body)
    assert Collision.check_collision_with_self([(100, 100), (120, 100), (100, 100)]) is True


def test_snake_movement():
    """Test snake movement logic."""
    snake = Snake((100, 100), 3)
    
    # Initial state
    assert snake.head == (100, 100)
    assert len(snake.body) == 3
    
    # Move snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Check new head position
    assert snake.head == (120, 100)
    assert len(snake.body) == 3  # Length should stay the same
    
    # Move snake down
    snake.change_direction((0, 1))
    snake.move()
    
    # Check new head position
    assert snake.head == (120, 120)
    assert len(snake.body) == 3  # Length should stay the same


def test_snake_growth():
    """Test snake growth logic."""
    snake = Snake((100, 100), 3)
    
    # Initial state
    assert len(snake.body) == 3
    
    # Grow snake
    snake.grow()
    
    # Check that snake grew
    assert len(snake.body) == 4
    
    # Check that tail segment was duplicated
    assert snake.body[-1] == snake.body[-2]


def test_food_generation():
    """Test food generation logic."""
    food = Food(800, 600, 20)
    snake_body = [(100, 100), (120, 100), (140, 100)]
    
    # Generate food
    food.generate_food(snake_body)
    
    # Check that food position is not overlapping with snake
    assert food.position not in snake_body


def test_game_over_conditions():
    """Test various game over conditions."""
    # Mock pygame to avoid display issues during testing
    with patch('pygame.init'), patch('pygame.display.set_mode'):
        game = Game(800, 600, 20)
        
        # Test wall collision
        game._snake = Snake((0, 100), 1)  # Snake head at wall
        game._update()
        assert game._game_over is True
        
        # Reset game
        game._restart_game()
        
        # Test self collision
        # Create a snake that will collide with itself
        game._snake = Snake((100, 100), 3)
        # Move the snake so that head touches its body
        game._snake.change_direction((1, 0))
        game._snake.move()
        game._snake.change_direction((0, 1))
        game._snake.move()
        game._snake.change_direction((-1, 0))
        game._snake.move()
        
        # Now check if collision is detected
        game._update()
        assert game._game_over is True


def test_score_system():
    """Test score system when snake eats food."""
    with patch('pygame.init'), patch('pygame.display.set_mode'):
        game = Game(800, 600, 20)
        
        # Set up a simple scenario where snake can eat food
        game._snake = Snake((100, 100), 1)
        game._food._position = (120, 100)  # Place food adjacent to snake
        
        # Move snake to eat food
        game._snake.change_direction((1, 0))
        game._update()
        
        # Check that score increased and food was replaced
        assert game._score == 10
        assert game._food.position != (120, 100)  # Food should have moved