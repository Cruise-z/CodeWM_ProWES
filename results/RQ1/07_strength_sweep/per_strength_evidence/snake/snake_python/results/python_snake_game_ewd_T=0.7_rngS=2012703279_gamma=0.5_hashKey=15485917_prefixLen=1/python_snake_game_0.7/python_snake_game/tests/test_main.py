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
    """Test that the game can be initialized without errors."""
    # Initialize pygame before creating game instance
    pygame.init()
    
    try:
        # Create a game instance with default parameters
        game = Game()
        
        # Verify game attributes are correctly initialized
        assert game._screen_width == 800
        assert game._screen_height == 600
        assert game._segment_size == 20
        assert game._game_over is False
        assert game._score == 0
        
        # Verify game objects are created
        assert isinstance(game._snake, Snake)
        assert isinstance(game._food, Food)
        assert isinstance(game._collision, Collision)
        
        # Verify snake initial position
        expected_initial_position = (400, 300)  # Center of 800x600 screen
        assert game._snake.head == expected_initial_position
        
        # Verify food is initially eaten (ready to be generated)
        assert game._food.is_eaten is True
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_snake_movement_and_growth():
    """Test basic snake movement and growth functionality."""
    pygame.init()
    
    try:
        # Create a simple game for testing
        game = Game(screen_width=400, screen_height=400, segment_size=20)
        
        # Store initial snake state
        initial_segments = game._snake.segments.copy()
        initial_length = len(initial_segments)
        
        # Move the snake once
        game._snake.move()
        
        # Check that snake moved (head position changed)
        assert game._snake.head != initial_segments[0]
        
        # Check that snake grew when food is consumed
        # First, we need to simulate food consumption
        game._food.generate_food((400, 400))
        game._food.consume()  # Mark food as eaten
        
        # Now simulate collision detection that would happen in update()
        # We'll directly call the growth and food generation logic
        game._snake.grow()
        
        # Check that snake grew
        new_segments = game._snake.segments
        assert len(new_segments) == initial_length + 1
        
    finally:
        pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    pygame.init()
    
    try:
        # Create a game instance
        game = Game(screen_width=400, screen_height=400, segment_size=20)
        
        # Test boundary collision - move snake to boundary
        # Set snake to be at edge of screen
        game._snake = Snake((0, 0), 20)
        
        # Check boundary collision
        boundaries = (400, 400)
        collision_result = game._collision.check_boundary_collision(game._snake, boundaries)
        assert collision_result is True
        
        # Test self collision - create a snake that intersects itself
        # This is a bit tricky to test directly, so we'll test the underlying method
        # Create a simple snake with overlapping segments for testing
        snake = Snake((100, 100), 20)
        snake._segments = [(100, 100), (120, 100), (100, 100)]  # Head overlaps with segment
        
        # Check self collision
        self_collision = game._collision.check_self_collision(snake)
        assert self_collision is True
        
        # Test food collision
        # Create snake at food position
        food = Food(20)
        food._position = (100, 100)
        food._is_eaten = False
        
        snake = Snake((100, 100), 20)
        
        # Check food collision
        food_collision = game._collision.check_food_collision(snake, food)
        assert food_collision is True
        
    finally:
        pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    pygame.init()
    
    try:
        # Create a game instance
        game = Game(screen_width=400, screen_height=400, segment_size=20)
        
        # Generate food
        boundaries = (400, 400)
        game._food.generate_food(boundaries)
        
        # Check that food was generated
        assert game._food.is_eaten is False
        assert game._food.position[0] % 20 == 0  # Should align to grid
        assert game._food.position[1] % 20 == 0  # Should align to grid
        
        # Check that food position is within bounds
        pos = game._food.position
        assert 0 <= pos[0] < 400
        assert 0 <= pos[1] < 400
        
    finally:
        pygame.quit()