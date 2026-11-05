"""
Test suite for the Flappy Bird game implementation.
Tests cover core game mechanics including initialization, physics, 
collision detection, scoring, and state management.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import (
    bird_hits_boundary,
    bird_hits_pipe,
    rects_intersect
)


def test_bird_initialization():
    """Test Bird object initialization and basic properties."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_gravity():
    """Test gravity application and vertical movement."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Apply gravity multiple times
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == gravity
    
    bird.apply_gravity(gravity)
    assert bird.vy == 2 * gravity
    
    # Update position with current velocity
    initial_y = bird.y
    bird.update_position()
    assert bird.y == initial_y + bird.vy


def test_bird_flap():
    """Test flap impulse application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Store initial velocity
    initial_vy = bird.vy
    
    # Apply flap
    flap_impulse = 8.0
    bird.flap()
    
    # Check that velocity changed by flap impulse
    assert bird.vy == initial_vy - flap_impulse


def test_bird_boundaries():
    """Test boundary collision detection."""
    bird = Bird(x=100.0, y=0.0, width=30, height=30)
    
    # Top boundary collision
    assert bird_hits_boundary(bird, 600) is True
    
    # Bottom boundary collision
    bird.y = 600.0
    assert bird_hits_boundary(bird, 600) is True
    
    # No collision
    bird.y = 300.0
    assert bird_hits_boundary(bird, 600) is False


def test_pipe_initialization():
    """Test Pipe object initialization."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    assert pipe.x == 300.0
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_movement():
    """Test pipe horizontal movement."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    dx = 3.0
    pipe.move(dx)
    
    assert pipe.x == 300.0 - dx  # Moving left


def test_pipe_gap_bounds():
    """Test calculation of gap boundaries."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2  # 175
    assert gap_bottom == 250 + 150 / 2  # 325


def test_pipe_body_regions():
    """Test calculation of upper and lower pipe body rectangles."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    world_height = 600
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe rectangle (from top to gap_top)
    expected_upper = (300.0, 0.0, 300.0 + 60, 175.0)
    assert upper_rect == expected_upper
    
    # Lower pipe rectangle (from gap_bottom to bottom)
    expected_lower = (300.0, 325.0, 300.0 + 60, 600.0)
    assert lower_rect == expected_lower


def test_collision_detection_rects_intersect():
    """Test rectangle intersection helper function."""
    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Non-intersecting rectangles
    rect_a = (0, 0, 5, 5)
    rect_b = (10, 10, 15, 15)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Touching edges (not intersecting)
    rect_a = (0, 0, 5, 5)
    rect_b = (5, 0, 10, 5)
    assert rects_intersect(rect_a, rect_b) is False


def test_collision_detection_bird_vs_boundary():
    """Test bird vs boundary collision detection."""
    # Bird at top boundary
    bird = Bird(x=100.0, y=0.0, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird at bottom boundary
    bird = Bird(x=100.0, y=600.0, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird inside boundaries
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_detection_bird_vs_pipe():
    """Test bird vs pipe collision detection."""
    # Create bird and pipe
    bird = Bird(x=300.0, y=300.0, width=30, height=30)
    pipe = Pipe(x=300.0, width=60, gap_y=300, gap_size=150)
    
    # Bird collides with upper pipe
    bird.y = 100.0
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird collides with lower pipe
    bird.y = 500.0
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird passes through gap
    bird.y = 300.0
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game object initialization."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(400, 600, 0.5, 3.0)
    
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic stepping functionality."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    
    # Initial state
    state = game.get_state()
    assert state['score'] == 0
    assert state['game_over'] is False
    assert state['completed'] is False
    
    # Step forward
    game.step()
    
    # Check bird moved due to gravity
    assert game.bird.y > 300.0
    assert game.bird.vy > 0.0


def test_game_step_with_flap():
    """Test stepping with flap action."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    
    # Flap
    game.flap()
    
    # Step forward
    game.step()
    
    # Check bird moved up due to flap
    assert game.bird.vy < 0.0  # Positive velocity means going up


def test_game_scoring():
    """Test scoring when bird passes through pipes."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    
    # Position bird to pass through pipe
    game.bird.x = 330.0  # Beyond the pipe's right edge
    
    # Step until pipe is scored
    for _ in range(20):
        game.step()
        if game.score == 1:
            break
    
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_detection():
    """Test collision detection during gameplay."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    
    # Position bird to hit the pipe
    game.bird.x = 300.0  # Same x position as pipe
    game.bird.y = 250.0  # Near the top of the pipe
    
    # Step until collision
    for _ in range(20):
        game.step()
        if game.bird.collided:
            break
    
    assert game.bird.collided is True
    assert game.state == 'game_over'


def test_game_reset():
    """Test resetting the game state."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe and score
    pipe = game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    game.bird.x = 330.0  # Position to trigger scoring
    
    # Take steps to get to a state
    for _ in range(20):
        game.step()
        if game.score == 1:
            break
    
    # Verify state before reset
    assert game.score == 1
    assert len(game.pipes) == 1
    
    # Reset game
    game.reset()
    
    # Check reset state
    assert game.score == 0
    assert len(game.pipes) == 0
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.state == 'running'


def test_game_completion():
    """Test game completion when no pipes remain and flag is set."""
    game = Game(400, 600, 0.5, 3.0)
    game.end_when_no_pipes = True  # Enable completion condition
    
    # Add a pipe and move it off screen
    pipe = game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    
    # Move the pipe off-screen to make it inactive
    for _ in range(200):
        game.step()
        if not pipe.active:
            break
    
    # Check completion condition
    assert game.state == 'completed'