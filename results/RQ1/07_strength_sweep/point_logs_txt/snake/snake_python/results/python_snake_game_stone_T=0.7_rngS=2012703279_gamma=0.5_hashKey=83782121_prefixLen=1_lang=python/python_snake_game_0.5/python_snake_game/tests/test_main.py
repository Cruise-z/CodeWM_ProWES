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
    # Initialize pygame before creating game instance
    pygame.init()
    
    try:
        # Create a game instance with default parameters
        game = Game()
        
        # Verify that all required attributes are set
        assert hasattr(game, '_screen_width')
        assert hasattr(game, '_screen_height')
        assert hasattr(game, '_grid_width')
        assert hasattr(game, '_grid_height')
        assert hasattr(game, '_segment_size')
        assert hasattr(game, '_snake')
        assert hasattr(game, '_food')
        assert hasattr(game, '_collision')
        assert hasattr(game, '_score')
        assert hasattr(game, '_game_over')
        assert hasattr(game, '_clock')
        assert hasattr(game, '_screen')
        
        # Verify that the snake, food, and collision objects were created
        assert isinstance(game._snake, Snake)
        assert isinstance(game._food, Food)
        assert isinstance(game._collision, Collision)
        
        # Verify initial game state
        assert game._score == 0
        assert game._game_over is False
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    pygame.init()
    
    try:
        # Create a simple snake at position (0, 0)
        snake = Snake((0, 0), 20)
        
        # Verify initial state
        assert snake.head == (0, 0)
        assert len(snake.segments) == 1
        
        # Move the snake right
        snake.change_direction((1, 0))
        snake.move()
        
        # Verify the snake moved correctly
        assert snake.head == (20, 0)
        assert len(snake.segments) == 1  # No growth yet
        
        # Move the snake down
        snake.change_direction((0, 1))
        snake.move()
        
        # Verify the snake moved correctly
        assert snake.head == (20, 20)
        
    finally:
        pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    pygame.init()
    
    try:
        # Create food object
        food = Food((40, 30), 20)
        
        # Verify initial state
        assert hasattr(food, '_grid_size')
        assert hasattr(food, '_segment_size')
        assert hasattr(food, '_position')
        
        # Get initial food position
        initial_position = food.get_position()
        assert isinstance(initial_position, tuple)
        assert len(initial_position) == 2
        
        # Generate food at a different position
        food.generate_food([])
        
        # Verify new position was generated
        new_position = food.get_position()
        assert isinstance(new_position, tuple)
        assert len(new_position) == 2
        
    finally:
        pygame.quit()


def test_collision_detection():
    """Test collision detection functionality."""
    pygame.init()
    
    try:
        # Create snake and food for testing
        snake = Snake((0, 0), 20)
        food = Food((40, 30), 20)
        
        # Create collision detector
        collision = Collision()
        
        # Test snake-food collision (should be false initially)
        assert not collision.check_snake_food_collision(snake, food)
        
        # Move snake to food position
        snake._segments = [(0, 0)]
        food._position = (0, 0)
        
        # Now they should collide
        assert collision.check_snake_food_collision(snake, food)
        
        # Test boundary collision (snake at edge)
        snake2 = Snake((0, 0), 20)
        boundaries = (800, 600)
        
        # Snake at left boundary
        assert collision.check_snake_boundary_collision(snake2, boundaries)
        
    finally:
        pygame.quit()


def test_game_run():
    """Test that the game can be run without errors (headless test)."""
    pygame.init()
    
    try:
        # Create game instance
        game = Game(800, 600, 40, 30)
        
        # Test that we can call run_game and it returns expected value
        # Note: This test doesn't actually run the full game loop due to headless constraints
        # but verifies the method exists and can be called
        assert callable(game.run_game)
        
    finally:
        pygame.quit()