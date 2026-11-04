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
        game._food._position = game._snake.head
        
        # Manually trigger a food collision
        collision_result = game._collision.check_collision(
            snake_head=game._snake.head,
            food_position=game._food.position,
            screen_width=game._screen_width,
            screen_height=game._screen_height,
            cell_size=game._cell_size,
            snake_segments=game._snake.segments
        )
        
        # Check that the collision was detected as food
        assert collision_result == "food"
        
        # Save pre-grow state
        pre_grow_segments = game._snake.segments[:]
        pre_grow_length = len(pre_grow_segments)
        
        # Grow the snake manually
        game._snake.grow()
        
        # Check that the snake grew
        post_grow_segments = game._snake.segments
        post_grow_length = len(post_grow_segments)
        
        assert post_grow_length == pre_grow_length + 1
        
        # Check that the last segment is at the same position as before
        assert post_grow_segments[-1] == pre_grow_segments[-1]
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_collision_detection():
    """Test the core rule: collision detection works correctly."""
    # Initialize pygame for this test
    pygame.init()
    
    try:
        # Create a simple game for testing
        game = Game(screen_width=400, screen_height=400, cell_size=20)
        
        # Test wall collision
        # Move snake outside the boundary
        game._snake._segments = [(0, 0)]  # Snake head at boundary
        game._snake._direction = (-1, 0)  # Moving left
        game._snake.move()
        
        collision_result = game._collision.check_collision(
            snake_head=game._snake.head,
            food_position=(1, 1),
            screen_width=game._screen_width,
            screen_height=game._screen_height,
            cell_size=game._cell_size,
            snake_segments=game._snake.segments
        )
        
        assert collision_result == "wall"
        
        # Test self collision
        # Reset snake position
        game._snake._segments = [(5, 5), (5, 6), (5, 7)]
        game._snake._direction = (0, -1)  # Moving up
        game._snake.move()
        
        collision_result = game._collision.check_collision(
            snake_head=game._snake.head,
            food_position=(1, 1),
            screen_width=game._screen_width,
            screen_height=game._screen_height,
            cell_size=game._cell_size,
            snake_segments=game._snake.segments
        )
        
        assert collision_result == "self"
        
        # Test food collision
        # Set snake head to match food position
        food_pos = (3, 3)
        game._food._position = food_pos
        game._snake._segments = [(3, 3)]
        game._snake._direction = (1, 0)  # Moving right
        
        collision_result = game._collision.check_collision(
            snake_head=game._snake.head,
            food_position=food_pos,
            screen_width=game._screen_width,
            screen_height=game._screen_height,
            cell_size=game._cell_size,
            snake_segments=game._snake.segments
        )
        
        assert collision_result == "food"
        
        # Test no collision
        game._snake._segments = [(0, 0)]
        game._food._position = (1, 1)
        
        collision_result = game._collision.check_collision(
            snake_head=game._snake.head,
            food_position=game._food.position,
            screen_width=game._screen_width,
            screen_height=game._screen_height,
            cell_size=game._cell_size,
            snake_segments=game._snake.segments
        )
        
        assert collision_result == "none"
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Initialize pygame for this test
    pygame.init()
    
    try:
        # Create a simple game for testing
        game = Game(screen_width=400, screen_height=400, cell_size=20)
        
        # Get initial snake segments
        snake_segments = [(5, 5), (5, 6), (5, 7)]
        
        # Generate food
        game._food.generate_food(snake_segments)
        
        # Check that food was generated
        assert game._food.position is not None
        
        # Check that food is not overlapping with snake
        assert game._food.position not in snake_segments
        
        # Check that food is within bounds
        x, y = game._food.position
        max_x = game._screen_width // game._cell_size - 1
        max_y = game._screen_height // game._cell_size - 1
        
        assert 0 <= x <= max_x
        assert 0 <= y <= max_y
        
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
        
        # Check initial segments
        expected_segments = [(10, 10), (9, 10), (8, 10)]
        assert snake.segments == expected_segments
        assert snake.head == (10, 10)
        
        # Test with custom initial length
        snake2 = Snake(initial_position=(5, 5), initial_length=5)
        expected_segments2 = [(5, 5), (4, 5), (3, 5), (2, 5), (1, 5)]
        assert snake2.segments == expected_segments2
        assert snake2.head == (5, 5)
        
        # Check initial direction
        assert snake._direction == (1, 0)  # Right
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_snake_movement():
    """Test that the Snake class moves correctly."""
    # Initialize pygame for this test
    pygame.init()
    
    try:
        # Create a snake
        snake = Snake(initial_position=(5, 5))
        
        # Store initial state
        initial_segments = snake.segments[:]
        
        # Move the snake
        snake.move()
        
        # Check that head moved in the correct direction
        expected_new_head = (6, 5)  # Right direction
        assert snake.head == expected_new_head
        
        # Check that the body followed
        expected_new_segments = [(6, 5), (5, 5), (4, 5)]
        assert snake.segments == expected_new_segments
        
        # Move in a different direction
        snake.change_direction((0, 1))  # Down
        snake.move()
        
        expected_new_head2 = (6, 6)
        assert snake.head == expected_new_head2
        
        expected_new_segments2 = [(6, 6), (6, 5), (5, 5)]
        assert snake.segments == expected_new_segments2
        
        # Try to prevent 180-degree turn (should not change direction)
        snake.change_direction((0, -1))  # Up (reverse of current down)
        assert snake._direction == (0, 1)  # Should remain down
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_snake_growth():
    """Test that the Snake class grows correctly."""
    # Initialize pygame for this test
    pygame.init()
    
    try:
        # Create a snake
        snake = Snake(initial_position=(5, 5))
        
        # Store initial state
        initial_length = len(snake.segments)
        
        # Grow the snake
        snake.grow()
        
        # Check that the snake grew by one segment
        assert len(snake.segments) == initial_length + 1
        
        # Check that the new segment is at the tail position
        tail = snake.segments[-1]
        assert tail == (4, 5)  # Tail should be at previous head position
        
    finally:
        # Clean up pygame
        pygame.quit()