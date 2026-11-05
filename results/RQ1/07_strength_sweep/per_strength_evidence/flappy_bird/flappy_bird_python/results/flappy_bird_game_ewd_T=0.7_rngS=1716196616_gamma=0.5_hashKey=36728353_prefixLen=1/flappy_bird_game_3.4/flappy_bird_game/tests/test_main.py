"""
Test suite for the Flappy Bird game implementation.
Tests cover core game logic including bird physics, pipe movement,
collision detection, scoring, and game state transitions.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_bird_initialization():
    """Test Bird initialization and basic properties."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Initial velocity should be 0
    assert bird.vy == 0.0
    
    # After flapping, velocity should change
    bird.flap()
    assert bird.vy == -8.0  # Default flap_impulse


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Apply gravity
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5  # Velocity increases due to gravity


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    bird.vy = 5.0
    
    initial_y = bird.y
    bird.update_position()
    
    assert bird.y == initial_y + bird.vy


def test_bird_bounds():
    """Test Bird boundary calculation."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 320.0


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    bird.vy = 5.0
    bird.alive = False
    
    bird.reset(x=200.0, y=400.0)
    
    assert bird.x == 200.0
    assert bird.y == 400.0
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization and properties."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    assert pipe.x == 300.0
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    initial_x = pipe.x
    pipe.move(-3.0)
    
    assert pipe.x == initial_x - 3.0


def test_pipe_gap_bounds():
    """Test Pipe gap boundary calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2  # 175
    assert gap_bottom == 250 + 150 / 2  # 325


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(600)  # World height = 600
    
    # Upper pipe region (from top to gap_top)
    expected_upper = (300.0, 0.0, 360.0, 175.0)
    assert upper_rect == expected_upper
    
    # Lower pipe region (from gap_bottom to bottom)
    expected_lower = (300.0, 325.0, 360.0, 600.0)
    assert lower_rect == expected_lower


def test_collision_rects_intersect():
    """Test rectangle intersection helper function."""
    from flappy_bird_game.collision import rects_intersect
    
    # Non-overlapping rectangles
    a = (0, 0, 10, 10)
    b = (15, 15, 25, 25)
    assert rects_intersect(a, b) is False
    
    # Overlapping rectangles
    a = (0, 0, 10, 10)
    b = (5, 5, 15, 15)
    assert rects_intersect(a, b) is True
    
    # Touching edges (should not intersect)
    a = (0, 0, 10, 10)
    b = (10, 0, 20, 10)
    assert rects_intersect(a, b) is False


def test_bird_hits_boundary():
    """Test Bird boundary collision detection."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    # Bird within boundaries
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False
    
    # Bird hits bottom boundary
    bird.y = 580.0  # Just below bottom boundary (600 - 20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird hits top boundary
    bird.y = 0.0
    bird.x = 100.0
    assert bird_hits_boundary(bird, 600) is True


def test_bird_hits_pipe():
    """Test Bird pipe collision detection."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    pipe = Pipe(x=90.0, width=60, gap_y=250, gap_size=150)
    
    # Bird should hit pipe (overlapping upper pipe region)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Move bird away from pipe
    bird.x = 200.0
    bird.y = 300.0
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game initialization."""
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
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.x == 80.0
    assert game.bird.y == 300.0
    assert game.end_when_no_pipes is True


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game stepping functionality."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    initial_score = game.score
    initial_state = game.state
    
    # Step the game
    game.step()
    
    # Verify state progression
    assert game.state == initial_state  # Still running
    assert game.score == initial_score  # No scoring yet
    assert game.bird.y > 300.0  # Bird should fall due to gravity
    assert game.pipes[0].x < 300  # Pipe should have moved left


def test_game_flap():
    """Test flap functionality in game."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    initial_velocity = game.bird.vy
    game.flap()
    
    assert game.bird.vy == initial_velocity - 8.0  # Should be reduced by flap_impulse


def test_game_scoring():
    """Test scoring when bird passes pipes."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add a pipe that the bird can pass
    pipe = game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    
    # Position bird at the pipe's x coordinate to trigger scoring
    game.bird.x = 130  # Just after the pipe (right side)
    game.bird.y = 300  # Center of gap
    
    # Step forward enough times to trigger scoring
    for _ in range(20):
        game.step()
        if game.state != 'running':
            break
    
    # Score should be incremented
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_detection():
    """Test collision detection triggers game over."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add a pipe that will cause collision
    game.add_pipe(x=80, width=60, gap_y=300, gap_size=150)
    
    # Position bird at collision point
    game.bird.x = 80
    game.bird.y = 300  # Inside pipe
    
    # Step to trigger collision
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add a pipe and score some points
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.bird.x = 360  # Position to trigger scoring
    game.step()  # Trigger scoring
    
    # Reset game
    game.reset()
    
    # State should be reset
    assert game.score == 0
    assert game.state == 'running'
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert len(game.pipes) == 0
    assert game.bird.x == 80.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0


def test_game_completion():
    """Test game completion when no pipes remain."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Disable pipe creation (end when no pipes)
    game.end_when_no_pipes = True
    
    # Add a pipe that moves off screen
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Step many times to move pipe completely off screen
    for _ in range(200):
        game.step()
        if game.state != 'running':
            break
    
    # Game should be in completed state since no pipes are active
    assert game.state == 'completed'