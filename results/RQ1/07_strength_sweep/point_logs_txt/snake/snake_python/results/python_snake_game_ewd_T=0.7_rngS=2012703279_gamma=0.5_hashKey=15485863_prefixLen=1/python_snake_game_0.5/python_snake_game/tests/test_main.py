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
    """Test that the Game class can be initialized without errors."""
    # Initialize Pygame before creating game instance
    pygame.init()
    
    try:
        # Create a game instance with default parameters
        game = Game()
        
        # Verify game attributes are set correctly
        assert game._screen_width == 800
        assert game._screen_height == 600
        assert game._grid_width == 40
        assert game._grid_height == 30
        assert game._segment_size == 20
        assert game._score == 0
        assert game._game_over is False
        
        # Verify game objects are created
        assert isinstance(game._snake, Snake)
        assert isinstance(game._food, Food)
        
        # Verify snake initial position
        expected_initial_position = [(40 // 2 * 20, 30 // 2 * 20)]
        assert game._snake.segments == expected_initial_position
        
        # Verify food position is generated
        assert game._food.position is not None
        
    finally:
        # Clean up Pygame
        pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    pygame.init()
    
    try:
        # Create a simple snake for testing
        initial_position = [(100, 100), (80, 100), (60, 100)]
        snake = Snake(initial_position, 20)
        
        # Verify initial state
        assert snake.segments == initial_position
        assert snake.head == (100, 100)
        
        # Move the snake
        snake.move()
        
        # Verify movement
        expected_new_segments = [(120, 100), (100, 100), (80, 100)]
        assert snake.segments == expected_new_segments
        
        # Change direction and move again
        snake.change_direction((-1, 0))  # Move left
        snake.move()
        
        expected_new_segments_2 = [(80, 100), (100, 100), (120, 100)]
        assert snake.segments == expected_new_segments_2
        
    finally:
        pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    pygame.init()
    
    try:
        # Create food instance
        food = Food(40, 30, 20)
        
        # Verify initial position
        assert food.position is not None
        
        # Store original position
        original_position = food.position
        
        # Generate new food
        food.generate_food()
        
        # Verify new position is different (probabilistically)
        # Note: This might fail occasionally due to randomness, but very unlikely
        assert food.position != original_position
        
        # Verify position is within bounds
        x, y = food.position
        assert 0 <= x < 40 * 20  # grid_width * segment_size
        assert 0 <= y < 30 * 20  # grid_height * segment_size
        
    finally:
        pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    pygame.init()
    
    try:
        # Create rectangles for testing
        rect1 = pygame.Rect(0, 0, 20, 20)
        rect2 = pygame.Rect(10, 10, 20, 20)
        rect3 = pygame.Rect(50, 50, 20, 20)
        
        # Test overlapping rectangles
        assert Collision.check_collision(rect1, rect2) is True
        
        # Test non-overlapping rectangles
        assert Collision.check_collision(rect1, rect3) is False
        
        # Test boundary collision (boundary at screen edges)
        screen_width, screen_height = 800, 600
        head_rect = pygame.Rect(-1, 0, 20, 20)  # Collides with left boundary
        
        assert Collision.check_boundary_collision(
            head_rect, screen_width, screen_height) is True
        
        # Test non-boundary collision
        head_rect2 = pygame.Rect(100, 100, 20, 20)
        assert Collision.check_boundary_collision(
            head_rect2, screen_width, screen_height) is False
        
    finally:
        pygame.quit()


def test_runtime_wiring():
    """Test that the main components can be imported and used together."""
    # Test imports work
    from python_snake_game import game, snake, food, collision
    
    # Test that we can create instances of all core classes
    snake_instance = snake.Snake([(100, 100)], 20)
    food_instance = food.Food(40, 30, 20)
    collision_instance = collision.Collision()
    
    # Verify basic functionality
    assert snake_instance.segments == [(100, 100)]
    assert food_instance.position is not None
    assert isinstance(collision_instance, collision.Collision)
    
    # Test game creation (this will require pygame initialization)
    pygame.init()
    try:
        game_instance = game.Game()
        assert isinstance(game_instance, game.Game)
    finally:
        pygame.quit()