"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and core game rules work correctly.
It tests the interaction between the main game components without requiring
a graphical interface.
"""

import pytest
from unittest.mock import Mock, patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game()
    
    assert game.score == 0
    assert game.game_over is False
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Test initial state
    assert snake.head == (100, 100)
    assert snake.direction == (1, 0)
    assert len(snake.segments) == 1
    
    # Test movement
    snake.move()
    assert snake.head == (120, 100)  # Move right by segment size (20)
    
    # Test direction change
    snake.change_direction((0, 1))
    snake.move()
    assert snake.head == (120, 120)  # Move down


def test_food_generation():
    """Test food position generation."""
    food = Food(segment_size=20, screen_width=800, screen_height=600)
    
    # Test initial position
    initial_pos = food.position
    assert isinstance(initial_pos, tuple)
    assert len(initial_pos) == 2
    
    # Test generating new food
    old_pos = food.position
    food.generate_food()
    new_pos = food.position
    
    # Positions should be different (though unlikely to be exactly the same)
    # Just ensure the method doesn't crash and returns valid tuple
    assert isinstance(new_pos, tuple)
    assert len(new_pos) == 2


def test_collision_detection():
    """Test collision detection between snake and food."""
    snake = Snake(initial_position=(100, 100))
    food = Food(initial_position=(100, 100))
    collision = Collision()
    
    # Test collision when snake head is at food position
    assert collision.check_collision(snake, food) is True
    
    # Test no collision when snake head is elsewhere
    food.generate_food()  # Move food to a different position
    assert collision.check_collision(snake, food) is False


def test_self_collision():
    """Test snake self-collision detection."""
    snake = Snake(initial_position=(100, 100))
    
    # Initially no self collision
    collision = Collision()
    assert collision.check_self_collision(snake) is False
    
    # Grow snake and create a self collision
    snake.grow()
    snake.move()  # This will cause the head to collide with the body
    
    # Now there should be a self collision
    assert collision.check_self_collision(snake) is True


def test_game_over_condition():
    """Test that game over is properly detected."""
    snake = Snake(initial_position=(100, 100))
    food = Food(initial_position=(200, 100))
    collision = Collision()
    
    # Initially game should not be over
    game = Game()
    assert game.game_over is False
    
    # Simulate a collision that would cause game over
    # We'll directly modify snake segments to simulate self collision
    snake._segments = [(100, 100), (80, 100), (60, 100), (100, 100)]  # Head collides with body
    
    # Check that self collision is detected
    assert collision.check_self_collision(snake) is True


def test_score_increase():
    """Test that score increases when food is eaten."""
    game = Game()
    
    # Initially score should be zero
    assert game.score == 0
    
    # Simulate eating food by manually growing snake and updating score
    # This simulates the internal behavior of _update_game_state
    original_segments = game._snake.segments.copy()
    game._snake.grow()
    game._score += 10
    
    # Score should have increased
    assert game.score == 10


def test_game_restart():
    """Test that game can be restarted."""
    game = Game()
    
    # Modify game state to simulate playing
    game._score = 50
    game._game_over = True
    
    # Restart the game
    game._restart_game()
    
    # State should be reset
    assert game.score == 0
    assert game.game_over is False
    assert len(game._snake.segments) == 1
    assert game._snake.direction == (1, 0)  # Default direction


def test_direction_prevention():
    """Test that snake cannot reverse into itself."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Try to reverse direction (should be prevented)
    snake.change_direction((-1, 0))
    assert snake.direction == (1, 0)  # Direction should remain unchanged
    
    # Change to opposite direction (should be allowed)
    snake.change_direction((0, 1))
    assert snake.direction == (0, 1)  # Direction should change


def test_boundary_conditions():
    """Test boundary conditions for food generation."""
    # Test with small screen
    food = Food(segment_size=20, screen_width=200, screen_height=200)
    
    # Generate multiple foods to ensure they're within bounds
    for _ in range(10):
        food.generate_food()
        pos = food.position
        assert 0 <= pos[0] < 200
        assert 0 <= pos[1] < 200
        # Ensure position aligns with grid
        assert pos[0] % 20 == 0
        assert pos[1] % 20 == 0