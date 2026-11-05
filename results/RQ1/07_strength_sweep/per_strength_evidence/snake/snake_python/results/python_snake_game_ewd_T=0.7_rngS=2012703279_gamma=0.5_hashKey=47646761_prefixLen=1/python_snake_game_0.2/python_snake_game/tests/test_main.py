"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be properly
initialized and that core game mechanics work as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    # Initialize Pygame for testing
    pygame.init()
    
    try:
        # Create a game instance with default parameters
        game = Game()
        
        # Verify that all components are properly initialized
        assert game.snake is not None
        assert game.food is not None
        assert game.collision is not None
        assert game.screen is not None
        assert game.clock is not None
        
        # Verify initial game state
        assert game.score == 0
        assert game.game_over is False
        
        # Verify snake initial state
        assert len(game.snake.get_all_segments()) == 1
        assert game.snake.get_head_position() == (
            game.grid_width // 2 * game.segment_size,
            game.grid_height // 2 * game.segment_size
        )
        
        # Verify food position is set
        assert game.food.get_position() is not None
        
    finally:
        pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize Pygame for testing
    pygame.init()
    
    try:
        # Create a simple game instance
        game = Game(screen_width=400, screen_height=300, 
                   grid_width=20, grid_height=15, segment_size=20)
        
        # Get initial snake position
        initial_head = game.snake.get_head_position()
        
        # Move the snake
        game.snake.move()
        
        # Check that the snake moved
        new_head = game.snake.get_head_position()
        assert new_head != initial_head
        
        # Check that the snake has grown in length (should be 2 now)
        assert len(game.snake.get_all_segments()) == 2
        
    finally:
        pygame.quit()


def test_food_generation():
    """Test that food can be generated and positioned correctly."""
    # Initialize Pygame for testing
    pygame.init()
    
    try:
        # Create a simple game instance
        game = Game(screen_width=400, screen_height=300, 
                   grid_width=20, grid_height=15, segment_size=20)
        
        # Store original food position
        original_position = game.food.get_position()
        
        # Generate new food
        game.food.generate_food()
        
        # Check that food position changed
        new_position = game.food.get_position()
        assert new_position != original_position
        
        # Verify food position is within grid bounds
        x, y = new_position
        assert 0 <= x < game.screen_width
        assert 0 <= y < game.screen_height
        
    finally:
        pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Initialize Pygame for testing
    pygame.init()
    
    try:
        # Create a simple game instance
        game = Game(screen_width=400, screen_height=300, 
                   grid_width=20, grid_height=15, segment_size=20)
        
        # Create a snake at the same position as food to test collision
        game.snake = Snake((0, 0), 20)
        game.food = Food(20, 15, 20)
        game.food.position = (0, 0)  # Place food at snake head
        
        # Test collision detection
        collision_result = game.collision.check_collision(game.snake, game.food)
        assert collision_result is True
        
        # Test boundary collision (snake at edge)
        game.snake = Snake((-20, 0), 20)  # Snake head outside left boundary
        boundary_collision = game.collision.check_boundary_collision(game.snake)
        assert boundary_collision is True
        
        # Test self collision (snake with itself)
        game.snake = Snake((0, 0), 20)
        game.snake.segments = [(0, 0), (20, 0), (0, 0)]  # Create self-collision
        self_collision = game.collision.check_self_collision(game.snake)
        assert self_collision is True
        
    finally:
        pygame.quit()


def test_game_over_conditions():
    """Test that game over conditions are properly detected."""
    # Initialize Pygame for testing
    pygame.init()
    
    try:
        # Create a simple game instance
        game = Game(screen_width=400, screen_height=300, 
                   grid_width=20, grid_height=15, segment_size=20)
        
        # Test boundary collision
        game.snake = Snake((-20, 0), 20)  # Snake head outside left boundary
        game.update()
        assert game.game_over is True
        
        # Reset game state
        game.game_over = False
        
        # Test self collision
        game.snake = Snake((0, 0), 20)
        game.snake.segments = [(0, 0), (20, 0), (0, 0)]  # Create self-collision
        game.update()
        assert game.game_over is True
        
    finally:
        pygame.quit()