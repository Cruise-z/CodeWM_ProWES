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
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False
    assert bird.flap_impulse == -8.0


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Initial velocity should be 0
    assert bird.vy == 0.0
    
    # After flapping, velocity should change
    bird.flap()
    assert bird.vy == -8.0  # flap_impulse value


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Apply gravity
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5  # gravity adds to velocity


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    bird.vy = 5.0
    
    # Update position
    bird.update_position()
    assert bird.y == 305.0  # y + vy


def test_bird_bounds():
    """Test Bird boundary calculation."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    left, top, right, bottom = bird.bounds()
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 330.0


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    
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
    
    # Move pipe left by 3 units
    pipe.move(-3.0)
    assert pipe.x == 297.0


def test_pipe_gap_bounds():
    """Test Pipe gap boundary calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250.0  # gap_y
    assert gap_bottom == 400.0  # gap_y + gap_size


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    # Test with world height of 600
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe rectangle: (x, 0, x+width, gap_y)
    assert upper_rect == (300.0, 0.0, 360.0, 250.0)
    
    # Lower pipe rectangle: (x, gap_y+gap_size, x+width, world_height)
    assert lower_rect == (300.0, 400.0, 360.0, 600.0)


def test_collision_bird_boundaries():
    """Test collision detection with world boundaries."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    # Test collision with bottom boundary
    bird = Bird(x=100.0, y=600.0, width=30, height=30)
    result = bird_hits_boundary(bird, 600)
    assert result is True
    
    # Test no collision with bottom boundary
    bird.y = 570.0
    result = bird_hits_boundary(bird, 600)
    assert result is False
    
    # Test collision with top boundary
    bird.y = 0.0
    result = bird_hits_boundary(bird, 600)
    assert result is True


def test_collision_bird_pipe_upper():
    """Test collision between Bird and upper pipe region."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    bird = Bird(x=320.0, y=200.0, width=30, height=30)
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    # Bird should hit upper pipe region
    result = bird_hits_pipe(bird, pipe, 600)
    assert result is True


def test_collision_bird_pipe_lower():
    """Test collision between Bird and lower pipe region."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    bird = Bird(x=320.0, y=450.0, width=30, height=30)
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    # Bird should hit lower pipe region
    result = bird_hits_pipe(bird, pipe, 600)
    assert result is True


def test_collision_bird_pipe_no_collision():
    """Test no collision between Bird and pipe."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    bird = Bird(x=320.0, y=300.0, width=30, height=30)
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    # Bird should not collide with pipe (in gap)
    result = bird_hits_pipe(bird, pipe, 600)
    assert result is False


def test_collision_rects_intersect():
    """Test rectangle intersection logic."""
    from flappy_bird_game.collision import rects_intersect
    
    # Overlapping rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True
    
    # Non-overlapping rectangles
    rect1 = (0, 0, 5, 5)
    rect2 = (10, 10, 15, 15)
    assert rects_intersect(rect1, rect2) is False


def test_game_initialization():
    """Test Game initialization and basic properties."""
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
    """Test basic game step functionality."""
    game = Game(400, 600, 0.5, 3.0)
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Initial state
    initial_state = game.get_state()
    assert initial_state['state'] == 'running'
    assert initial_state['score'] == 0
    assert game.bird.alive is True
    
    # Step the game
    game.step()
    
    # State should remain running
    state_after_step = game.get_state()
    assert state_after_step['state'] == 'running'
    assert state_after_step['score'] == 0
    assert game.bird.alive is True


def test_game_flap():
    """Test flap functionality."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Initial velocity
    initial_velocity = game.bird.vy
    assert initial_velocity == 0.0
    
    # Flap
    game.flap()
    
    # Velocity should change
    assert game.bird.vy == -8.0  # flap_impulse value


def test_game_scoring():
    """Test scoring when bird passes a pipe."""
    game = Game(400, 600, 0.5, 3.0)
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird at the trailing edge of the pipe (before scoring)
    game.bird.x = 360  # Just after pipe end
    game.bird.y = 300  # Within pipe gap
    
    # Step to trigger scoring logic
    game.step()
    
    # Score should be 0 since bird hasn't passed the pipe yet
    assert game.score == 0
    
    # Now move bird past pipe (after scoring threshold)
    game.bird.x = 370  # After the pipe
    
    # Step again
    game.step()
    
    # Score should be 1 now
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_detection():
    """Test game collision detection logic."""
    game = Game(400, 600, 0.5, 3.0)
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 320
    game.bird.y = 200  # Above pipe
    
    # Step to trigger collision
    game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(400, 600, 0.5, 3.0)
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Modify game state
    game.score = 5
    game.bird.alive = False
    game.state = 'game_over'
    
    # Reset game
    game.reset()
    
    # All should reset to initial state
    assert game.score == 0
    assert game.state == 'running'
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert len(game.pipes) == 0
    assert game.bird.x == 100.0  # Default bird position
    assert game.bird.y == 300.0  # Default bird position


def test_game_completion():
    """Test game completion when no pipes remain."""
    game = Game(400, 600, 0.5, 3.0)
    game.end_when_no_pipes = True
    
    # Add and remove a pipe (simulate pipe going off screen)
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    pipe.active = False  # Mark as inactive
    
    # Step to trigger completion check
    game.step()
    
    # Game should be completed
    assert game.state == 'completed'