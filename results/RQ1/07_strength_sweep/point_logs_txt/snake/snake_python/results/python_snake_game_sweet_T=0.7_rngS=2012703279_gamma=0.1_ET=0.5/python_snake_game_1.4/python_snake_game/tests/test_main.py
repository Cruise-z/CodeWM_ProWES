"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and core game rules work correctly.
It focuses on the integration between the main components without UI dependencies.
"""

import sys
from unittest.mock import patch, MagicMock
from typing import Any

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake, Direction
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the game initializes correctly with default values."""
    game = Game()
    
    # Check that game components are properly initialized
    assert game.score == 0
    assert game.game_over is False
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert game._cell_size == 30
    
    # Check that snake, food, and collision components exist
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Check initial snake position
    expected_initial_position = [(10, 7)]  # Center of 20x15 grid
    assert game._snake.body == expected_initial_position


def test_snake_movement():
    """Test basic snake movement functionality."""
    initial_position = [(5, 5)]
    snake = Snake(initial_position)
    
    # Test initial state
    assert snake.head == (5, 5)
    assert snake.body == [(5, 5)]
    
    # Move snake right
    snake.change_direction(Direction.RIGHT)
    snake.move()
    
    # Check that snake moved correctly
    assert snake.head == (6, 5)
    assert snake.body == [(6, 5)]
    
    # Move snake down
    snake.change_direction(Direction.DOWN)
    snake.move()
    
    # Check that snake moved correctly
    assert snake.head == (6, 6)
    assert snake.body == [(6, 6), (6, 5)]


def test_snake_growth():
    """Test snake growth when eating food."""
    initial_position = [(5, 5)]
    snake = Snake(initial_position)
    
    # Grow the snake
    snake.grow()
    snake.move()  # This should add a segment without removing the tail
    
    # Check that snake grew
    assert snake.length() == 2
    assert snake.body == [(6, 5), (5, 5)]
    
    # Move again to see if it maintains both segments
    snake.move()
    assert snake.length() == 3
    assert snake.body == [(7, 5), (6, 5), (5, 5)]


def test_food_generation():
    """Test food generation logic."""
    food = Food(20, 15)
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    new_position = food.position
    
    # Position should have changed
    assert old_position != new_position
    
    # Position should be within grid bounds
    x, y = new_position
    assert 0 <= x < 20
    assert 0 <= y < 15


def test_food_eaten_detection():
    """Test detection of food being eaten."""
    food = Food(20, 15)
    snake = Snake([(5, 5)])
    
    # Food should not be eaten initially
    assert not food.is_eaten(snake.head)
    
    # Move snake to food position
    snake._body = [(food.position[0], food.position[1])]
    
    # Food should now be eaten
    assert food.is_eaten(snake.head)


def test_collision_detection():
    """Test collision detection logic."""
    collision = Collision(20, 15)
    snake = Snake([(5, 5)])
    food = Food(20, 15)
    
    # No collision initially
    assert not collision.check_collision(snake, food)
    
    # Test wall collision (snake head at boundary)
    snake = Snake([(-1, 5)])  # Head at left boundary
    assert collision.check_wall_collision(snake)
    
    # Test self collision (snake head at body position)
    snake = Snake([(5, 5), (5, 6), (5, 5)])  # Head collides with body
    assert collision.check_self_collision(snake)
    
    # Test food collision
    snake = Snake([(food.position[0], food.position[1])])
    assert collision.check_food_collision(snake, food)


def test_game_over_conditions():
    """Test that game over conditions are detected correctly."""
    game = Game()
    
    # Test wall collision
    game._snake = Snake([(-1, 5)])  # Snake head at left boundary
    game._update_game_state()
    assert game.game_over is True
    
    # Reset game state
    game = Game()
    
    # Test self collision
    game._snake = Snake([(5, 5), (5, 6), (5, 5)])  # Head collides with body
    game._update_game_state()
    assert game.game_over is True


def test_score_tracking():
    """Test that score increases when food is eaten."""
    game = Game()
    
    # Initially score should be zero
    assert game.score == 0
    
    # Simulate eating food
    game._snake = Snake([game._food.position])  # Snake at food position
    game._update_game_state()
    
    # Score should increase
    assert game.score == 1


def test_main_function_runtime_wiring():
    """Test that main function can be called without errors."""
    # Mock pygame to avoid actual display initialization
    with patch('pygame.init') as mock_init, \
         patch('pygame.display.set_mode') as mock_display, \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.quit') as mock_quit, \
         patch('pygame.event.get', return_value=[MagicMock(type=pygame.QUIT)]):
        
        # Mock the game loop to exit quickly
        with patch.object(Game, '_update_game_state') as mock_update, \
             patch.object(Game, '_draw_game') as mock_draw:
            
            # Create a game instance and call run_game
            game = Game()
            result = game.run_game()
            
            # Should return None on success
            assert result is None
            
            # All mocks should have been called
            mock_init.assert_called_once()
            mock_display.assert_called_once()
            mock_clock.assert_called_once()
            mock_update.assert_called()
            mock_draw.assert_called()
            mock_quit.assert_called_once()


if __name__ == "__main__":
    # Run tests if this file is executed directly
    test_game_initialization()
    test_snake_movement()
    test_snake_growth()
    test_food_generation()
    test_food_eaten_detection()
    test_collision_detection()
    test_game_over_conditions()
    test_score_tracking()
    test_main_function_runtime_wiring()
    print("All tests passed!")