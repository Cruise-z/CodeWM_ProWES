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
        
        # Verify that game objects were created
        assert game is not None
        assert hasattr(game, '_snake')
        assert hasattr(game, '_food')
        assert hasattr(game, '_game_over')
        assert hasattr(game, '_score')
        
        # Verify snake properties
        assert isinstance(game._snake, Snake)
        assert len(game._snake.segments) > 0
        
        # Verify food properties
        assert isinstance(game._food, Food)
        
        # Verify initial game state
        assert game._game_over is False
        assert game._score == 0
        
    finally:
        pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    pygame.init()
    
    try:
        # Create a simple snake
        initial_position = [(100, 100), (80, 100), (60, 100)]
        snake = Snake(initial_position)
        
        # Store initial head position
        initial_head = snake.head
        
        # Move the snake
        snake.move()
        
        # Check that head moved correctly
        expected_head = (120, 100)  # Should move right by 20 pixels
        assert snake.head == expected_head
        
        # Check that segments shifted properly
        assert len(snake.segments) == 3
        assert snake.segments[0] == expected_head
        assert snake.segments[1] == initial_position[0]
        assert snake.segments[2] == initial_position[1]
        
    finally:
        pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    pygame.init()
    
    try:
        # Create food with a small grid for easier testing
        food = Food(grid_width=10, grid_height=10)
        
        # Generate food multiple times to ensure randomness
        positions = set()
        for _ in range(10):
            old_pos = food.position
            food.generate_food()
            new_pos = food.position
            positions.add(new_pos)
            assert new_pos != old_pos  # Should generate different positions
        
        # Ensure we got multiple unique positions (probabilistically)
        assert len(positions) > 1
        
    finally:
        pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    pygame.init()
    
    try:
        # Create test data
        snake_head = (100, 100)
        food_rect = pygame.Rect(100, 100, 20, 20)
        
        # Test food collision
        assert Collision.check_food_collision(snake_head, food_rect) is True
        
        # Test boundary collision - inside bounds
        assert Collision.check_boundary_collision((50, 50), 800, 600) is False
        
        # Test boundary collision - outside bounds
        assert Collision.check_boundary_collision((-10, 50), 800, 600) is True
        assert Collision.check_boundary_collision((810, 50), 800, 600) is True
        assert Collision.check_boundary_collision((50, -10), 800, 600) is True
        assert Collision.check_boundary_collision((50, 610), 800, 600) is True
        
        # Test self collision - no collision case
        segments = [(100, 100), (80, 100), (60, 100)]
        assert Collision.check_self_collision(segments) is False
        
        # Test self collision - collision case
        segments_with_collision = [(100, 100), (80, 100), (100, 100)]  # Head collides with body
        assert Collision.check_self_collision(segments_with_collision) is True
        
    finally:
        pygame.quit()


def test_game_loop_integration():
    """Test integration of core components in a minimal game loop scenario."""
    pygame.init()
    
    try:
        # Create game instance
        game = Game(screen_width=200, screen_height=200, grid_width=10, grid_height=10)
        
        # Test that we can access game components
        assert isinstance(game._snake, Snake)
        assert isinstance(game._food, Food)
        
        # Test snake movement
        original_head = game._snake.head
        game._update_game_state()
        new_head = game._snake.head
        
        # Head should have moved
        assert new_head != original_head
        
        # Test food generation doesn't crash
        game._food.generate_food()
        assert game._food.position is not None
        
        # Test collision detection works
        collision_result = Collision.check_food_collision(
            game._snake.head, 
            game._food.rect
        )
        assert isinstance(collision_result, bool)
        
    finally:
        pygame.quit()