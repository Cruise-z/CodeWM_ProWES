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
    """Test that the Game class can be initialized properly."""
    # Initialize pygame for this test
    pygame.init()
    
    try:
        # Create a Game instance with default parameters
        game = Game()
        
        # Verify that game components are properly initialized
        assert game is not None
        assert hasattr(game, '_snake')
        assert hasattr(game, '_food')
        assert hasattr(game, '_collision')
        assert hasattr(game, '_game_over')
        assert hasattr(game, '_score')
        assert hasattr(game, '_clock')
        assert hasattr(game, '_font')
        
        # Verify that the snake was initialized correctly
        assert isinstance(game._snake, Snake)
        
        # Verify that the food was initialized correctly
        assert isinstance(game._food, Food)
        
        # Verify that the collision handler was initialized correctly
        assert isinstance(game._collision, Collision)
        
        # Verify initial game state
        assert game._game_over is False
        assert game._score == 0
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_snake_movement_and_growth():
    """Test the core rule: snake moves and grows when eating food."""
    # Initialize pygame for this test
    pygame.init()
    
    try:
        # Create a simple game for testing
        game = Game(screen_width=400, screen_height=400, cell_size=20)
        
        # Get initial snake state
        initial_segments = game._snake.segments
        initial_length = len(initial_segments)
        
        # Simulate the snake eating food
        # First, we need to move the snake so that it can potentially eat food
        # We'll set up a scenario where the snake can eat food
        original_head = game._snake.head
        original_direction = game._snake._direction
        
        # Change direction to move toward the food
        game._snake.change_direction((0, 1))  # Move down
        game._snake.move()
        
        # Now simulate eating food
        # We'll directly manipulate the game state to test the core rule
        # Set food to the snake's new head position (this would normally happen in update_game_state)
        old_head = game._snake.head
        game._food._position = old_head
        
        # Check if collision detection recognizes food
        collision_result = game._collision.check_collision(
            snake_head=old_head,
            food_position=game._food.position,
            screen_width=game._screen_width,
            screen_height=game._screen_height,
            cell_size=game._cell_size,
            snake_segments=game._snake.segments
        )
        
        # Verify that the collision is detected as food
        assert collision_result == "food"
        
        # Now test the actual game update when eating food
        # Save current state
        old_score = game._score
        old_segments = game._snake.segments[:]
        
        # Perform the update (this simulates what happens when snake eats food)
        game._update_game_state()
        
        # Check that score increased
        assert game._score == old_score + 1
        
        # Check that snake grew
        assert len(game._snake.segments) == len(old_segments) + 1
        
        # Check that the last segment is at the same position as the old tail
        old_tail = old_segments[-1]
        new_tail = game._snake.segments[-1]
        assert new_tail == old_tail
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_collision_detection():
    """Test the core collision detection logic."""
    # Initialize pygame for this test
    pygame.init()
    
    try:
        # Create a simple game for testing
        game = Game(screen_width=400, screen_height=400, cell_size=20)
        
        # Test wall collision
        # Set snake head to a position that would hit wall
        game._snake._segments = [(0, 0)]  # Snake head at origin
        game._snake._direction = (-1, 0)  # Moving left (should hit wall)
        
        collision_result = game._collision.check_collision(
            snake_head=(0, 0),
            food_position=(5, 5),
            screen_width=game._screen_width,
            screen_height=game._screen_height,
            cell_size=game._cell_size,
            snake_segments=[(0, 0)]
        )
        
        # Should detect wall collision
        assert collision_result == "wall"
        
        # Test self collision
        # Set snake head to a position that would collide with body
        game._snake._segments = [(5, 5), (5, 4), (5, 3), (5, 2), (5, 1)]
        game._snake._direction = (0, 1)  # Moving up
        
        collision_result = game._collision.check_collision(
            snake_head=(5, 5),
            food_position=(10, 10),
            screen_width=game._screen_width,
            screen_height=game._screen_height,
            cell_size=game._cell_size,
            snake_segments=[(5, 5), (5, 4), (5, 3), (5, 2), (5, 1)]
        )
        
        # Should detect self collision
        assert collision_result == "self"
        
        # Test food collision
        game._snake._segments = [(5, 5)]
        game._food._position = (5, 5)
        
        collision_result = game._collision.check_collision(
            snake_head=(5, 5),
            food_position=(5, 5),
            screen_width=game._screen_width,
            screen_height=game._screen_height,
            cell_size=game._cell_size,
            snake_segments=[(5, 5)]
        )
        
        # Should detect food collision
        assert collision_result == "food"
        
        # Test no collision
        game._snake._segments = [(5, 5)]
        game._food._position = (10, 10)
        
        collision_result = game._collision.check_collision(
            snake_head=(5, 5),
            food_position=(10, 10),
            screen_width=game._screen_width,
            screen_height=game._screen_height,
            cell_size=game._cell_size,
            snake_segments=[(5, 5)]
        )
        
        # Should not detect any collision
        assert collision_result == "none"
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    # Initialize pygame for this test
    pygame.init()
    
    try:
        # Test with default parameters
        snake = Snake(initial_position=(10, 10))
        assert snake is not None
        assert len(snake.segments) == 3  # Default length
        assert snake.head == (10, 10)  # Head at initial position
        
        # Test with custom initial length
        snake = Snake(initial_position=(5, 5), initial_length=5)
        assert len(snake.segments) == 5
        assert snake.head == (5, 5)
        
        # Check segment positions
        expected_positions = [(5, 5), (4, 5), (3, 5), (2, 5), (1, 5)]
        assert snake.segments == expected_positions
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_food_generation():
    """Test that the Food class generates food correctly."""
    # Initialize pygame for this test
    pygame.init()
    
    try:
        # Create a food instance
        food = Food(screen_width=400, screen_height=400, cell_size=20)
        
        # Check initial position
        assert food is not None
        assert food.position is not None
        
        # Check that position is within bounds
        x, y = food.position
        assert 0 <= x <= 19  # 400/20 = 20, so max x is 19
        assert 0 <= y <= 19  # 400/20 = 20, so max y is 19
        
    finally:
        # Clean up pygame
        pygame.quit()