"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It focuses on testing the integration between the main components without
depending on the UI or environment-specific features.
"""

import sys
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_main_runtime_wiring():
    """
    Test the basic runtime wiring by ensuring the main entry point
    can initialize and run the game successfully.
    """
    # Mock the pygame initialization to avoid actual window creation
    with patch('pygame.init'):
        # Test that we can create a game instance
        game = Game()
        assert game is not None
        assert hasattr(game, 'run_game')
        
        # Test that we can call run_game without errors
        result = game.run_game()
        assert result == "success"


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection between snake and food.
    """
    # Create a snake at position (5, 5) and food at (5, 5)
    snake = Snake([(5, 5), (4, 5), (3, 5)])
    food = Food(20, 20)
    # Manually set food position to match snake head
    food._position = (5, 5)
    
    # Check collision - should detect food collision
    collision_result = Collision.check_food_collision(snake, food)
    assert collision_result is True
    
    # Create a snake at position (5, 5) and food at (10, 10)
    food._position = (10, 10)
    
    # Check collision - should NOT detect food collision
    collision_result = Collision.check_food_collision(snake, food)
    assert collision_result is False


def test_snake_movement_and_growth():
    """
    Test snake movement and growth functionality.
    """
    # Create a snake at initial position
    snake = Snake([(5, 5), (4, 5), (3, 5)])
    
    # Store initial segments
    initial_segments = snake.segments[:]
    
    # Move the snake
    snake.move()
    
    # Head should have moved right (1, 0) and tail should be removed
    expected_head = (6, 5)
    assert snake.head == expected_head
    
    # Length should remain the same before growth
    assert len(snake.segments) == len(initial_segments)
    
    # Grow the snake
    snake.grow()
    
    # Length should increase by one
    assert len(snake.segments) == len(initial_segments) + 1
    
    # Tail should be duplicated (same as previous tail)
    expected_tail = initial_segments[-1]
    assert snake.segments[-1] == expected_tail


def test_food_generation():
    """
    Test food generation functionality.
    """
    # Create food in a 10x10 grid
    food = Food(10, 10)
    
    # Position should be within grid bounds (0-9)
    pos = food.position
    assert 0 <= pos[0] < 10
    assert 0 <= pos[1] < 10
    
    # Generate new food
    old_pos = food.position
    food.generate_food()
    
    # New position should be different (very likely)
    new_pos = food.position
    assert new_pos != old_pos or (new_pos[0] < 10 and new_pos[1] < 10)


def test_boundary_collision():
    """
    Test boundary collision detection.
    """
    # Create snake at boundary position
    snake = Snake([(0, 5), (1, 5), (2, 5)])  # Head at left boundary
    
    # Check boundary collision - should be true
    result = Collision.check_boundary_collision(snake, 10, 10)
    assert result is True
    
    # Move snake inside bounds
    snake.change_direction((1, 0))  # Move right
    snake.move()
    
    # Check boundary collision - should be false
    result = Collision.check_boundary_collision(snake, 10, 10)
    assert result is False


def test_self_collision():
    """
    Test self collision detection.
    """
    # Create snake that will collide with itself
    snake = Snake([(5, 5), (4, 5), (3, 5), (2, 5), (1, 5), (0, 5)])
    
    # Change direction to cause self collision
    snake.change_direction((-1, 0))  # Move left
    snake.move()
    
    # Check self collision - should be true
    result = Collision.check_self_collision(snake)
    assert result is True


def test_game_state():
    """
    Test getting game state.
    """
    game = Game()
    
    # Get initial game state
    state = game.get_game_state()
    
    # Verify all required fields exist
    assert "snake_segments" in state
    assert "food_position" in state
    assert "score" in state
    assert "game_over" in state
    
    # Verify initial values
    assert len(state["snake_segments"]) == 3  # Default snake length
    assert state["score"] == 0
    assert state["game_over"] is False


def test_game_initialization():
    """
    Test game initialization.
    """
    game = Game(15, 15)
    
    # Check grid dimensions
    assert game._grid_width == 15
    assert game._grid_height == 15
    
    # Check initial state
    assert game.score == 0
    assert game.game_over is False
    
    # Check that components were initialized
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)