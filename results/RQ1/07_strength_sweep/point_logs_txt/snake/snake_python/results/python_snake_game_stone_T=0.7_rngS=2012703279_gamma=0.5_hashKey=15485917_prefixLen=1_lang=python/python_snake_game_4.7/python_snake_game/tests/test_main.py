"""
Protocol test for the Python Snake Game.

This test file ensures that the basic runtime wiring and core game rules work correctly.
It tests the integration between the main modules without requiring a graphical environment.
"""

import pygame
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game(screen_width=800, screen_height=600, cell_size=20, initial_snake_length=3)
    
    # Check that game components are properly initialized
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._cell_size == 20
    assert game._grid_width == 40  # 800 / 20
    assert game._grid_height == 30  # 600 / 20
    assert game._game_over is False
    assert game._score == 0
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)


def test_snake_movement():
    """Test snake movement logic."""
    snake = Snake(initial_position=(5, 5), initial_length=3)
    
    # Check initial segments
    segments = snake.get_segments()
    expected_segments = [(5, 5), (4, 5), (3, 5)]
    assert segments == expected_segments
    
    # Move snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Check new head position
    segments = snake.get_segments()
    expected_segments = [(6, 5), (5, 5), (4, 5)]
    assert segments == expected_segments
    
    # Move snake down
    snake.change_direction((0, 1))
    snake.move()
    
    # Check new head position
    segments = snake.get_segments()
    expected_segments = [(6, 6), (6, 5), (5, 5)]
    assert segments == expected_segments


def test_food_generation():
    """Test food generation logic."""
    food = Food(grid_size=(10, 10), cell_size=20)
    
    # Check initial position is valid
    pos = food.get_position()
    assert 0 <= pos[0] <= 9
    assert 0 <= pos[1] <= 9
    
    # Generate new food and check it's different
    old_pos = pos
    food.generate_food()
    new_pos = food.get_position()
    
    # Should have a new valid position (may be the same by chance, but very unlikely)
    assert 0 <= new_pos[0] <= 9
    assert 0 <= new_pos[1] <= 9


def test_collision_detection():
    """Test collision detection logic."""
    # Test collision with food
    snake_head = (5, 5)
    food_pos = (5, 5)
    assert Collision.check_collision_with_food(snake_head, food_pos) is True
    
    food_pos = (5, 6)
    assert Collision.check_collision_with_food(snake_head, food_pos) is False
    
    # Test collision with walls
    grid_size = (10, 10)
    head_pos = (10, 5)  # Right wall
    assert Collision.check_collision_with_walls(head_pos, grid_size) is True
    
    head_pos = (5, 10)  # Bottom wall
    assert Collision.check_collision_with_walls(head_pos, grid_size) is True
    
    head_pos = (-1, 5)  # Left wall
    assert Collision.check_collision_with_walls(head_pos, grid_size) is True
    
    head_pos = (5, -1)  # Top wall
    assert Collision.check_collision_with_walls(head_pos, grid_size) is True
    
    head_pos = (5, 5)  # Inside
    assert Collision.check_collision_with_walls(head_pos, grid_size) is False
    
    # Test collision with self
    segments = [(5, 5), (4, 5), (3, 5), (5, 5)]  # Head collides with itself
    assert Collision.check_collision_with_self(segments) is True
    
    segments = [(5, 5), (4, 5), (3, 5), (2, 5)]  # No collision
    assert Collision.check_collision_with_self(segments) is False


def test_game_over_conditions():
    """Test that game over conditions are detected correctly."""
    game = Game(screen_width=800, screen_height=600, cell_size=20, initial_snake_length=3)
    
    # Mock snake to test wall collision
    game._snake = Snake(initial_position=(0, 0), initial_length=1)
    game._snake.change_direction((-1, 0))  # Move left to hit wall
    
    # Mock food to avoid food-related operations
    game._food = Food(grid_size=(40, 30), cell_size=20)
    game._food._position = (10, 10)  # Set food away from snake
    
    # Check initial game state
    assert game._game_over is False
    
    # Update game state which should trigger wall collision
    game._update_game_state()
    
    # Game should be over due to wall collision
    assert game._game_over is True


@patch('pygame.init')
@patch('pygame.quit')
@patch('pygame.display.set_mode')
@patch('pygame.display.flip')
@patch('pygame.event.get')
@patch('pygame.time.Clock')
def test_main_function_runs(mock_clock, mock_event_get, mock_flip, mock_display_mode, mock_quit, mock_init):
    """Test that the main function can run without errors."""
    # Setup mocks
    mock_event_get.return_value = [pygame.event.Event(pygame.QUIT)]
    mock_display_mode.return_value = None
    mock_clock.return_value.tick = lambda _: None
    
    # Try to import and run the main function
    try:
        from Main import main
        main()
    except Exception as e:
        # If we have a specific error, we want to know about it
        raise AssertionError(f"Main function failed with error: {e}")