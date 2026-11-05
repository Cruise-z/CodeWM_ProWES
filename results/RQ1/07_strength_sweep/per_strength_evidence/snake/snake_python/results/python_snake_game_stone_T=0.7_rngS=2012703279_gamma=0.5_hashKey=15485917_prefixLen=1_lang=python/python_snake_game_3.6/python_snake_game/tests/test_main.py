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
    """Test that the Game object can be initialized correctly."""
    # Initialize pygame before creating Game instance
    pygame.init()
    
    # Create a Game instance with default parameters
    game = Game()
    
    # Verify that game components are properly initialized
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_screen')
    assert hasattr(game, '_game_running')
    assert hasattr(game, '_score')
    
    # Clean up pygame
    pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize pygame
    pygame.init()
    
    # Create a snake at a known position
    initial_pos = (5, 5)
    snake = Snake(initial_pos, initial_length=3)
    
    # Verify initial segments
    segments = snake.segments
    assert len(segments) == 3
    assert segments[0] == initial_pos  # Head should be at initial position
    assert segments[1] == (4, 5)      # Second segment should be to the left
    assert segments[2] == (3, 5)      # Third segment should be further left
    
    # Move the snake
    snake.move()
    
    # Verify new head position
    new_head = snake.head
    assert new_head == (6, 5)  # Should have moved right
    
    # Clean up pygame
    pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    # Initialize pygame
    pygame.init()
    
    # Create food with specific dimensions
    screen_width = 800
    screen_height = 600
    cell_size = 20
    food = Food(screen_width, screen_height, cell_size)
    
    # Verify initial position is set
    pos = food.position
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    
    # Verify position is within valid grid bounds
    max_x = screen_width // cell_size - 1
    max_y = screen_height // cell_size - 1
    assert 0 <= pos[0] <= max_x
    assert 0 <= pos[1] <= max_y
    
    # Clean up pygame
    pygame.quit()


def test_collision_detection():
    """Test collision detection logic."""
    # Initialize pygame
    pygame.init()
    
    # Define test parameters
    screen_width = 800
    screen_height = 600
    cell_size = 20
    snake_segments = [(5, 5), (4, 5), (3, 5)]
    food_pos = (10, 10)
    
    # Test no collision case
    collision_result = Collision.check_collision(
        snake_head=(6, 5),
        food_position=food_pos,
        screen_width=screen_width,
        screen_height=screen_height,
        cell_size=cell_size,
        snake_segments=snake_segments
    )
    assert collision_result == 'none'
    
    # Test wall collision case
    collision_result = Collision.check_collision(
        snake_head=(-1, 5),
        food_position=food_pos,
        screen_width=screen_width,
        screen_height=screen_height,
        cell_size=cell_size,
        snake_segments=snake_segments
    )
    assert collision_result == 'wall'
    
    # Test self collision case
    collision_result = Collision.check_collision(
        snake_head=(5, 5),
        food_position=food_pos,
        screen_width=screen_width,
        screen_height=screen_height,
        cell_size=cell_size,
        snake_segments=snake_segments
    )
    assert collision_result == 'self'
    
    # Test food collision case
    collision_result = Collision.check_collision(
        snake_head=(10, 10),
        food_position=food_pos,
        screen_width=screen_width,
        screen_height=screen_height,
        cell_size=cell_size,
        snake_segments=snake_segments
    )
    assert collision_result == 'food'
    
    # Clean up pygame
    pygame.quit()


def test_game_integration():
    """Test integration between game components."""
    # Initialize pygame
    pygame.init()
    
    # Create a minimal game instance
    game = Game(screen_width=400, screen_height=300, cell_size=20)
    
    # Verify that the game initializes with correct components
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert game._screen is not None
    assert game._game_running is False  # Should not be running initially
    assert game._score == 0
    
    # Verify snake starts in the center
    head = game._snake.head
    expected_center_x = 400 // 20 // 2  # 10
    expected_center_y = 300 // 20 // 2  # 7
    assert head == (expected_center_x, expected_center_y)
    
    # Verify food is generated
    assert game._food.position is not None
    
    # Clean up pygame
    pygame.quit()