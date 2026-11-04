"""
Protocol-level test for the Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring that the core functionality
works as expected without UI dependencies.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game(width=800, height=600, segment_size=20)
    
    assert game.width == 800
    assert game.height == 600
    assert game.segment_size == 20
    assert game.grid_width == 40  # 800 // 20
    assert game.grid_height == 30  # 600 // 20
    assert game.score == 0
    assert game.running is False


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_pos = (100, 100)
    snake = Snake(initial_position=initial_pos, segment_size=20)
    
    assert snake.segment_size == 20
    assert snake.body == [initial_pos]
    assert snake.direction == (1, 0)  # Start moving right


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    assert food.grid_width == 40
    assert food.grid_height == 30
    assert food.segment_size == 20
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    assert collision.grid_width == 40
    assert collision.grid_height == 30
    assert collision.segment_size == 20


def test_snake_movement():
    """Test that the Snake moves correctly."""
    initial_pos = (100, 100)
    snake = Snake(initial_position=initial_pos, segment_size=20)
    
    # Move the snake
    snake.move()
    
    # Head should have moved 20 pixels to the right (default direction)
    assert snake.body[0] == (120, 100)


def test_snake_growth():
    """Test that the Snake grows when instructed."""
    initial_pos = (100, 100)
    snake = Snake(initial_position=initial_pos, segment_size=20)
    
    # Grow the snake
    snake.grow()
    
    # Should have two segments now
    assert len(snake.body) == 2
    # Both segments should be at the same position (tail)
    assert snake.body[1] == (100, 100)


def test_food_generation():
    """Test that Food generates a new position."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    old_position = food.position
    
    # Generate new food
    food.generate_food()
    
    # Position should be different (though technically possible to be the same)
    # We'll just verify it's still a valid position
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert food.position[0] % 20 == 0  # Should align to grid
    assert food.position[1] % 20 == 0


def test_food_collision_detection():
    """Test collision detection between snake and food."""
    # Create a snake at position (20, 20)
    snake = Snake(initial_position=(20, 20), segment_size=20)
    # Create food at the same position
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    food.position = (20, 20)
    
    # Create collision detector
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    # Should detect collision
    assert collision.check_food_collision(snake, food) is True


def test_boundary_collision_detection():
    """Test boundary collision detection."""
    # Create a snake near the boundary
    snake = Snake(initial_position=(0, 0), segment_size=20)
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    # Should detect collision with left boundary
    assert collision.check_boundary_collision(snake) is True
    
    # Move snake inside bounds
    snake.body[0] = (100, 100)
    assert collision.check_boundary_collision(snake) is False


def test_self_collision_detection():
    """Test self collision detection."""
    snake = Snake(initial_position=(100, 100), segment_size=20)
    # Create a self collision by making head overlap with body
    snake.body = [(100, 100), (80, 100)]  # Head overlapping with first body segment
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    assert collision.check_self_collision(snake) is True


def test_game_over_conditions():
    """Test that game over conditions are properly detected."""
    # Test boundary collision
    snake = Snake(initial_position=(0, 0), segment_size=20)
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    assert collision.check_game_over(snake) is True
    
    # Test self collision
    snake = Snake(initial_position=(100, 100), segment_size=20)
    snake.body = [(100, 100), (80, 100)]
    assert collision.check_game_over(snake) is True


@patch('pygame.event.get')
@patch('pygame.display.flip')
@patch('pygame.time.Clock')
def test_game_run(mock_clock, mock_flip, mock_event_get):
    """Test that the game runs without errors."""
    # Mock pygame functions
    mock_event_get.return_value = [
        MagicMock(type=pygame.QUIT)
    ]
    mock_clock_instance = MagicMock()
    mock_clock.return_value = mock_clock_instance
    
    game = Game(width=800, height=600, segment_size=20)
    
    # Mock the drawing methods to avoid actual pygame rendering
    with patch.object(game, 'draw'):
        # Mock the handle_input method to prevent real input handling
        with patch.object(game, 'handle_input'):
            # Mock the update method to prevent actual game logic
            with patch.object(game, 'update'):
                # Run the game briefly
                result = game.run_game()
                
                # Should return a game over message
                assert "Game Over!" in result
                assert "Final Score:" in result
                assert result.endswith(str(game.score))


def test_game_reset():
    """Test that the game resets correctly."""
    game = Game(width=800, height=600, segment_size=20)
    
    # Modify some game state
    game.score = 50
    game.snake.body = [(100, 100), (80, 100)]
    
    # Reset the game
    game.reset_game()
    
    # Should reset to initial state
    assert game.score == 0
    assert game.running is False
    assert game.snake.body == [(400, 300)]  # Center position
    assert game.snake.direction == (1, 0)  # Default direction


def test_snake_direction_change():
    """Test that snake direction can be changed safely."""
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake.direction == (0, -1)
    
    # Try to reverse direction (should not work)
    snake.change_direction((0, 1))
    assert snake.direction == (0, -1)  # Should remain unchanged


def test_snake_get_positions():
    """Test that snake position getters work correctly."""
    initial_pos = (100, 100)
    snake = Snake(initial_position=initial_pos, segment_size=20)
    
    # Test head position
    head_pos = snake.get_head_position()
    assert head_pos == initial_pos
    
    # Test body positions
    body_positions = snake.get_body_positions()
    assert body_positions == [initial_pos]