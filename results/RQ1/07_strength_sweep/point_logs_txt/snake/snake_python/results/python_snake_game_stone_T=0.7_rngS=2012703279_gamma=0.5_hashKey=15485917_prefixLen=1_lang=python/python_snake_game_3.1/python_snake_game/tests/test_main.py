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
        # Set food to the snake's new head position to simulate collision
        game._food._position = game._snake.head
        
        # Save current segments before growing
        old_segments = game._snake.segments
        
        # Grow the snake (this simulates eating food)
        game._snake.grow()
        
        # Check that the snake grew by one segment
        new_segments = game._snake.segments
        assert len(new_segments) == len(old_segments) + 1
        
        # Check that the new segment matches the tail segment
        assert new_segments[-1] == old_segments[-1]
        
        # Check that the head position is unchanged (since we're growing, not moving)
        assert game._snake.head == old_segments[0]
        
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
        
        # Test collision with wall
        # Set snake head to a position that would hit wall
        game._snake._segments = [(0, 0)]  # Snake head at origin
        collision_result = Collision.check_collision(
            snake_head=(0, 0),
            food_position=(5, 5),
            screen_width=400,
            screen_height=400,
            cell_size=20,
            snake_segments=[(0, 0)]
        )
        assert collision_result == "wall"
        
        # Test collision with self
        game._snake._segments = [(5, 5), (5, 6), (5, 7), (5, 6)]  # Self collision at index 3
        collision_result = Collision.check_collision(
            snake_head=(5, 6),
            food_position=(0, 0),
            screen_width=400,
            screen_height=400,
            cell_size=20,
            snake_segments=[(5, 5), (5, 6), (5, 7), (5, 6)]
        )
        assert collision_result == "self"
        
        # Test collision with food
        game._snake._segments = [(5, 5)]
        collision_result = Collision.check_collision(
            snake_head=(5, 5),
            food_position=(5, 5),
            screen_width=400,
            screen_height=400,
            cell_size=20,
            snake_segments=[(5, 5)]
        )
        assert collision_result == "food"
        
        # Test no collision
        collision_result = Collision.check_collision(
            snake_head=(5, 5),
            food_position=(10, 10),
            screen_width=400,
            screen_height=400,
            cell_size=20,
            snake_segments=[(5, 5)]
        )
        assert collision_result == "none"
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_food_generation():
    """Test that food can be generated and avoid snake segments."""
    # Initialize pygame for this test
    pygame.init()
    
    try:
        # Create a simple game for testing
        game = Game(screen_width=400, screen_height=400, cell_size=20)
        
        # Set up a snake at a known position
        snake_segments = [(5, 5), (5, 6), (5, 7)]
        
        # Generate new food, ensuring it doesn't collide with snake
        game._food.generate_food(snake_segments)
        
        # Check that food position is not in snake segments
        food_position = game._food.position
        assert food_position not in snake_segments
        
        # Check that food position is within bounds
        max_x = 400 // 20 - 1
        max_y = 400 // 20 - 1
        assert 0 <= food_position[0] <= max_x
        assert 0 <= food_position[1] <= max_y
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    # Initialize pygame for this test
    pygame.init()
    
    try:
        # Create a snake at a specific position with default length
        initial_pos = (10, 10)
        snake = Snake(initial_pos, initial_length=3)
        
        # Check initial segments
        expected_segments = [(10, 10), (9, 10), (8, 10)]
        assert snake.segments == expected_segments
        assert snake.head == (10, 10)
        
        # Check initial direction
        assert snake._direction == (1, 0)  # Right direction
        
        # Check that segments property returns a copy
        segments_copy = snake.segments
        segments_copy.append((100, 100))
        assert snake.segments != segments_copy
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_snake_movement():
    """Test that the Snake class moves correctly."""
    # Initialize pygame for this test
    pygame.init()
    
    try:
        # Create a snake at a specific position
        initial_pos = (5, 5)
        snake = Snake(initial_pos, initial_length=2)
        
        # Move the snake
        snake.move()
        
        # Check that head moved in the current direction (right)
        expected_head = (6, 5)
        assert snake.head == expected_head
        
        # Check that the body followed
        expected_segments = [(6, 5), (5, 5)]
        assert snake.segments == expected_segments
        
        # Change direction and move again
        snake.change_direction((0, -1))  # Up
        snake.move()
        
        # Check new head position
        expected_head = (6, 4)
        assert snake.head == expected_head
        
        # Check that the body followed
        expected_segments = [(6, 4), (6, 5)]
        assert snake.segments == expected_segments
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_snake_direction_change():
    """Test that the Snake class properly handles direction changes."""
    # Initialize pygame for this test
    pygame.init()
    
    try:
        # Create a snake at a specific position
        initial_pos = (5, 5)
        snake = Snake(initial_pos, initial_length=1)
        
        # Check initial direction
        assert snake._direction == (1, 0)  # Right
        
        # Change direction to left (valid)
        snake.change_direction((-1, 0))
        assert snake._direction == (-1, 0)
        
        # Try to reverse direction (should not change)
        snake.change_direction((1, 0))
        assert snake._direction == (-1, 0)
        
        # Change to up direction
        snake.change_direction((0, -1))
        assert snake._direction == (0, -1)
        
        # Change to down direction
        snake.change_direction((0, 1))
        assert snake._direction == (0, 1)
        
    finally:
        # Clean up pygame
        pygame.quit()