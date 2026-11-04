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
    # Initialize pygame for testing
    pygame.init()
    
    try:
        # Create a game instance with default parameters
        game = Game()
        
        # Verify that all components were initialized correctly
        assert game.snake is not None
        assert game.food is not None
        assert game.collision is not None
        assert game.screen_width == 800
        assert game.screen_height == 600
        assert game.segment_size == 20
        assert game.score == 0
        assert game.game_over is False
    finally:
        pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    try:
        # Create a snake instance
        snake = Snake(initial_position=(100, 100), segment_size=20)
        
        # Store initial position
        initial_head = snake.head
        
        # Move the snake
        snake.move()
        
        # Verify the snake moved correctly
        # Head should have moved in the current direction (right by default)
        expected_x = initial_head[0] + 20  # Moving right by segment size
        expected_y = initial_head[1]       # Y position unchanged
        
        assert snake.head[0] == expected_x
        assert snake.head[1] == expected_y
    finally:
        pygame.quit()


def test_food_generation():
    """Test that food can be generated at random positions."""
    # Initialize pygame for testing
    pygame.init()
    
    try:
        # Create a food instance
        food = Food(grid_width=40, grid_height=30, segment_size=20)
        
        # Generate food multiple times and verify positions
        for _ in range(10):
            old_position = food.get_position()
            food.generate_food()
            new_position = food.get_position()
            
            # Position should have changed
            assert old_position != new_position
            
            # Position should be within valid grid bounds
            x, y = new_position
            assert 0 <= x < 40
            assert 0 <= y < 30
    finally:
        pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    try:
        # Create a collision detector
        collision = Collision(screen_width=800, screen_height=600, segment_size=20)
        
        # Test boundary collision
        boundary_collision = collision.check_boundary_collision((-10, 100))
        assert boundary_collision is True
        
        boundary_collision = collision.check_boundary_collision((100, 700))
        assert boundary_collision is True
        
        # Test no boundary collision
        no_boundary_collision = collision.check_boundary_collision((100, 100))
        assert no_boundary_collision is False
        
        # Test self collision
        snake_body = [(100, 100), (120, 100), (140, 100)]
        self_collision = collision.check_self_collision((100, 100), snake_body)
        assert self_collision is True
        
        # Test no self collision
        no_self_collision = collision.check_self_collision((160, 100), snake_body)
        assert no_self_collision is False
        
        # Test food collision
        food_collision = collision.check_food_collision((100, 100), (100, 100))
        assert food_collision is True
        
        # Test no food collision
        no_food_collision = collision.check_food_collision((100, 100), (120, 100))
        assert no_food_collision is False
    finally:
        pygame.quit()


def test_game_wiring():
    """Test the basic wiring of the game components."""
    # Initialize pygame for testing
    pygame.init()
    
    try:
        # Create game components separately
        snake = Snake(segment_size=20)
        food = Food(grid_width=40, grid_height=30, segment_size=20)
        collision = Collision(screen_width=800, screen_height=600, segment_size=20)
        
        # Verify that we can create these components without errors
        assert snake is not None
        assert food is not None
        assert collision is not None
        
        # Verify snake properties
        assert snake.segment_size == 20
        assert snake.direction == (1, 0)  # Default direction is right
        
        # Verify food properties
        assert food.grid_width == 40
        assert food.grid_height == 30
        assert food.segment_size == 20
        
        # Verify collision properties
        assert collision.screen_width == 800
        assert collision.screen_height == 600
        assert collision.segment_size == 20
    finally:
        pygame.quit()