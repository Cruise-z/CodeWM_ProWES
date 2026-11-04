"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring the protocol compliance.
"""

import pygame
from unittest.mock import patch, MagicMock

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main game components can be instantiated and wired together."""
    # Test that we can create a game instance
    game = Game()
    
    # Verify that the game has the expected components
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify initial game state
    assert game._score == 0
    assert game._game_over is False
    assert game._running is True


def test_core_rule_snake_movement():
    """Test a small core rule: snake movement logic."""
    # Create a snake at a known position
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Verify initial state
    assert snake.head == initial_position
    assert len(snake.segments) == 1
    
    # Move the snake
    snake.move()
    
    # After moving, head should have changed
    expected_new_head = (120, 100)  # Moving right by segment size (20)
    assert snake.head == expected_new_head
    
    # Segment count should remain the same
    assert len(snake.segments) == 1


def test_core_rule_food_generation():
    """Test a small core rule: food generation logic."""
    # Create food with a known grid size
    grid_size = (20, 20)
    food = Food(grid_size)
    
    # Verify initial food position is set
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Generate new food and verify it's different
    old_position = food.position
    food.generate_food()
    new_position = food.position
    
    # Position should be different (though not guaranteed, it's highly likely)
    # We mainly want to ensure the method runs without error
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2


def test_core_rule_collision_detection():
    """Test a small core rule: collision detection logic."""
    # Create a simple collision detector
    screen_size = (800, 600)
    collision = Collision(screen_size)
    
    # Test boundary collision - inside boundary
    inside_position = (100, 100)
    assert not collision.check_boundary_collision(inside_position)
    
    # Test boundary collision - outside boundary
    outside_position = (-10, 100)
    assert collision.check_boundary_collision(outside_position)
    
    # Test self collision - no collision case
    segments_no_collision = [(100, 100), (120, 100), (140, 100)]
    assert not collision.check_self_collision(segments_no_collision)
    
    # Test self collision - collision case
    segments_with_collision = [(100, 100), (120, 100), (100, 100)]  # Head collides with segment
    assert collision.check_self_collision(segments_with_collision)


def test_game_over_conditions():
    """Test that game over conditions are properly handled."""
    # Create a game instance
    game = Game()
    
    # Mock the snake and food to control their behavior
    with patch.object(game, '_snake') as mock_snake, \
         patch.object(game, '_food') as mock_food, \
         patch.object(game, '_collision') as mock_collision:
        
        # Setup mocks
        mock_snake.head = (0, 0)  # Position that will trigger boundary collision
        mock_food.position = (100, 100)
        mock_collision.check_boundary_collision.return_value = True
        mock_collision.check_food_collision.return_value = False
        mock_collision.check_self_collision.return_value = False
        
        # Run one update cycle
        game._update_game_state()
        
        # Verify game over was set
        assert game._game_over is True


def test_score_update():
    """Test that score updates correctly when food is eaten."""
    # Create a game instance
    game = Game()
    
    # Mock the collision system to simulate food collision
    with patch.object(game, '_collision') as mock_collision:
        mock_collision.check_food_collision.return_value = True
        mock_collision.check_boundary_collision.return_value = False
        mock_collision.check_self_collision.return_value = False
        
        # Mock the snake and food to avoid actual movement
        with patch.object(game, '_snake') as mock_snake, \
             patch.object(game, '_food') as mock_food:
            
            # Setup mocks
            mock_snake.head = (100, 100)
            mock_food.position = (100, 100)
            
            # Run one update cycle
            game._update_game_state()
            
            # Verify score was incremented
            assert game._score == 10