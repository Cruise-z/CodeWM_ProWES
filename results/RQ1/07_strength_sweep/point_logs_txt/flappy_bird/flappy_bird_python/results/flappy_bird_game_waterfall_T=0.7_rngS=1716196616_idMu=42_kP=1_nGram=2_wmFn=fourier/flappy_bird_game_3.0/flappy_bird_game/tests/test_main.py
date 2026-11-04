"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
"""

import pytest
from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe, rects_intersect


def test_game_initialization():
    """Test that Game initializes with correct default values."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.bird is not None
    assert isinstance(game.bird, Bird)
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is True


def test_bird_initialization():
    """Test that Bird initializes with correct default values."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    assert bird.flap_impulse == -8.0


def test_bird_flap():
    """Test that Bird flap applies correct impulse."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Initial state
    assert bird.vy == 0
    
    # Flap
    bird.flap()
    
    # Should have upward velocity
    assert bird.vy == -8.0


def test_bird_apply_gravity():
    """Test that Bird applies gravity correctly."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Apply gravity multiple times
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5
    
    bird.apply_gravity(0.5)
    assert bird.vy == 1.0


def test_bird_update_position():
    """Test that Bird updates position based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Set velocity
    bird.vy = 2.0
    
    # Update position
    bird.update_position()
    
    # Position should increase by velocity
    assert bird.y == 302.0


def test_bird_bounds():
    """Test that Bird bounds calculation is correct."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_pipe_initialization():
    """Test that Pipe initializes with correct values."""
    pipe = Pipe(x=200, width=50, gap_y=200, gap_size=150)
    
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test that Pipe moves horizontally."""
    pipe = Pipe(x=200, width=50, gap_y=200, gap_size=150)
    
    # Move pipe
    pipe.move(-2.0)
    
    # Position should decrease
    assert pipe.x == 198.0


def test_pipe_gap_bounds():
    """Test that Pipe gap bounds are calculated correctly."""
    pipe = Pipe(x=200, width=50, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    # Gap starts at gap_y and goes up by gap_size
    assert gap_top == 200
    assert gap_bottom == 350


def test_pipe_body_regions():
    """Test that Pipe body regions are calculated correctly."""
    pipe = Pipe(x=200, width=50, gap_y=200, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe covers from top to gap_top
    assert upper_rect[0] == 200  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 250  # right
    assert upper_rect[3] == 200  # bottom
    
    # Lower pipe covers from gap_bottom to bottom
    assert lower_rect[0] == 200  # left
    assert lower_rect[1] == 350  # top
    assert lower_rect[2] == 250  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection detection."""
    # Rectangles that intersect
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True
    
    # Rectangles that don't intersect
    rect3 = (0, 0, 5, 5)
    rect4 = (6, 6, 10, 10)
    assert rects_intersect(rect3, rect4) is False
    
    # Rectangles sharing edges don't intersect
    rect5 = (0, 0, 5, 5)
    rect6 = (5, 0, 10, 5)
    assert rects_intersect(rect5, rect6) is False


def test_collision_bird_hits_boundary():
    """Test boundary collision detection."""
    # Bird inside bounds
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False
    
    # Bird hits top boundary
    bird.y = -10
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird hits bottom boundary
    bird.y = 600
    assert bird_hits_boundary(bird, 600) is True


def test_collision_bird_hits_pipe():
    """Test pipe collision detection."""
    # Bird outside pipe area - no collision
    bird = Bird(x=100, y=100, width=30, height=20)
    pipe = Pipe(x=200, width=50, gap_y=200, gap_size=150)
    
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Bird inside gap - no collision
    bird.y = 250
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Bird hits upper pipe
    bird.y = 150
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird hits lower pipe
    bird.y = 350
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_game_add_pipe():
    """Test adding pipes to game."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_basic_movement():
    """Test basic game step with gravity."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Check initial state
    state = game.get_state()
    assert state['bird']['vy'] == 0
    assert state['bird']['y'] == 300
    
    # Step the game
    game.step()
    
    # Velocity should increase due to gravity
    state = game.get_state()
    assert state['bird']['vy'] == 0.5
    assert state['bird']['y'] == 300.5


def test_game_step_with_flap():
    """Test game step with flap action."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Flap and then step
    game.flap()
    game.step()
    
    # Velocity should be negative (upward) due to flap
    state = game.get_state()
    assert state['bird']['vy'] == -7.5
    assert state['bird']['y'] == 292.5


def test_game_step_with_pipe_movement():
    """Test that pipes move horizontally."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Check initial position
    state = game.get_state()
    assert state['pipes'][0]['x'] == 300
    
    # Step game
    game.step()
    
    # Pipe should move left
    state = game.get_state()
    assert state['pipes'][0]['x'] == 298


def test_game_scoring():
    """Test that score increases when bird passes a pipe."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Add a pipe
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    # Move bird past the pipe (but before it scores)
    game.bird.x = 140
    game.bird.y = 250
    
    # Step game - should not score yet
    game.step()
    state = game.get_state()
    assert state['score'] == 0
    
    # Move bird further past the pipe (now it should score)
    game.bird.x = 150
    
    # Step game again - now should score
    game.step()
    state = game.get_state()
    assert state['score'] == 1


def test_game_collision_detection():
    """Test that game detects collisions properly."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Add a pipe that will collide
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 110
    game.bird.y = 250
    
    # Step game - should detect collision
    game.step()
    state = game.get_state()
    assert state['state'] == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test that game resets properly."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Add a pipe and score
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    game.bird.x = 150
    game.bird.y = 250
    game.step()  # This should score
    
    # Check that game has state
    state = game.get_state()
    assert state['score'] == 1
    
    # Reset game
    game.reset()
    
    # Check that game is back to initial state
    state = game.get_state()
    assert state['score'] == 0
    assert state['state'] == 'running'
    assert state['bird']['vy'] == 0
    assert state['bird']['y'] == 300
    assert len(state['pipes']) == 0
    assert game.bird.collided is False


def test_game_completion():
    """Test that game completes when no pipes remain."""
    game = Game(400, 600, 0.5, 2.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off-screen
    game.add_pipe(x=-100, width=50, gap_y=200, gap_size=150)
    game.step()  # Move pipe off-screen
    
    # Check that game completes
    state = game.get_state()
    assert state['state'] == 'completed'


def test_deterministic_behavior():
    """Test that game behaves deterministically."""
    # Create two identical games
    game1 = Game(400, 600, 0.5, 2.0)
    game2 = Game(400, 600, 0.5, 2.0)
    
    # Add same pipes to both
    game1.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game2.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Perform same actions
    game1.flap()
    game2.flap()
    
    # Step both games
    game1.step()
    game2.step()
    
    # Both should have identical states
    state1 = game1.get_state()
    state2 = game2.get_state()
    
    assert state1['bird']['y'] == state2['bird']['y']
    assert state1['bird']['vy'] == state2['bird']['vy']
    assert state1['score'] == state2['score']