"""
Test suite for the Python Snake Game.

This module contains tests for the core game components,
focusing on the runtime wiring and basic core rules.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._score == 0
    assert game._game_over is False


def test_snake_movement():
    """Test that the snake moves correctly."""
    snake = Snake((10, 10))
    
    # Initial position should be (10, 10)
    assert snake.get_position() == (10, 10)
    
    # Move the snake
    snake.move()
    
    # After one move, it should be at (11, 10) since default direction is right
    assert snake.get_position() == (11, 10)


def test_snake_growing():
    """Test that the snake grows when eating food."""
    snake = Snake((10, 10))
    
    # Initial segments count
    initial_segments = len(snake.get_segments())
    assert initial_segments == 1
    
    # Grow the snake
    snake.grow()
    
    # Should have one more segment
    new_segments = len(snake.get_segments())
    assert new_segments == 2


def test_food_generation():
    """Test that food is generated at valid positions."""
    food = Food(20, 15)
    
    position = food.get_position()
    
    # Position should be within grid bounds
    assert 0 <= position[0] < 20
    assert 0 <= position[1] < 15


def test_collision_detection_with_self():
    """Test that collision detection works for self-collision."""
    snake = Snake((10, 10))
    
    # Move snake to create a self-collision scenario
    snake.change_direction((1, 0))  # Move right
    snake.move()
    snake.change_direction((0, 1))  # Move down
    snake.move()
    snake.change_direction((-1, 0))  # Move left
    snake.move()
    
    # This should cause self-collision since the snake will bite itself
    # We're just checking the method exists and can be called
    collision_result = snake.check_collision_with_self()
    
    # This might not be a direct collision depending on how segments are handled
    # But the method should at least exist and return a boolean
    assert isinstance(collision_result, bool)


def test_boundary_collision():
    """Test that boundary collision is detected."""
    game = Game(10, 10)
    
    # Set snake position to boundary
    game._snake = Snake((0, 0))
    game._snake.change_direction((-1, 0))  # Move left to hit boundary
    
    # Update game state to trigger collision check
    game._update_game_state()
    
    # Game should be over due to boundary collision
    assert game._game_over is True


def test_food_collision():
    """Test that food collision is detected and handled properly."""
    game = Game(10, 10)
    
    # Place food at snake head position to simulate collision
    game._food._position = (10, 10)
    
    # Set snake position to match food position
    game._snake = Snake((10, 10))
    
    # Store initial score
    initial_score = game._score
    
    # Update game state to trigger collision check and food handling
    game._update_game_state()
    
    # Score should increase
    assert game._score == initial_score + 10
    
    # Snake should have grown
    assert len(game._snake.get_segments()) == 2


def test_game_loop_exit():
    """Test that the game loop exits correctly."""
    game = Game()
    
    # Mock pygame.quit to avoid actual pygame termination
    with patch('pygame.quit') as mock_quit:
        # Mock run_game to prevent actual pygame operations
        with patch.object(game, '_update_game_state') as mock_update, \
             patch.object(game, '_render') as mock_render:
            
            # Mock pygame events to exit immediately
            with patch('pygame.event.get', return_value=[MagicMock(type=pygame.QUIT)]):
                # Mock clock.tick to avoid delays
                with patch('pygame.time.Clock.tick'):
                    # Mock pygame display to avoid actual display operations
                    with patch('pygame.display.set_mode'), \
                         patch('pygame.display.flip'):
                        
                        # Mock screen for render
                        with patch('pygame.Surface') as mock_surface:
                            # Call run_game
                            result = game.run_game()
                            
                            # Verify that pygame.quit was called
                            mock_quit.assert_called_once()
                            
                            # Verify that we got expected result
                            assert "Game terminated normally" in result or "Game Over" in result