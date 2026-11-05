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
    bird.y = -10.0
    result = bird_hits_boundary(bird, 600)
    assert result is True


def test_collision_bird_pipe():
    """Test collision detection between Bird and Pipe."""
    from flappy_bird_game.collision import bird_hits_pipe, rects_intersect
    
    # Create a pipe with gap at y=250, size 150
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    # Create a bird that should hit the upper pipe
    bird_upper = Bird(x=320.0, y=200.0, width=30, height=30)
    result = bird_hits_pipe(bird_upper, pipe, 600)
    assert result is True
    
    # Create a bird that should hit the lower pipe
    bird_lower = Bird(x=320.0, y=450.0, width=30, height=30)
    result = bird_hits_pipe(bird_lower, pipe, 600)
    assert result is True
    
    # Create a bird that should miss the pipe (in gap)
    bird_gap = Bird(x=320.0, y=300.0, width=30, height=30)
    result = bird_hits_pipe(bird_gap, pipe, 600)
    assert result is False


def test_rects_intersect():
    """Test rectangle intersection logic."""
    from flappy_bird_game.collision import rects_intersect
    
    # Non-intersecting rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (15, 15, 25, 25)
    assert rects_intersect(rect1, rect2) is False
    
    # Intersecting rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True
    
    # One inside another
    rect1 = (0, 0, 20, 20)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True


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
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game stepping functionality."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Step the game
    game.step()
    
    # Bird should have fallen due to gravity
    assert game.bird.y > 300.0  # Initial y was 300
    assert game.state == 'running'


def test_game_flap():
    """Test the flap action in the game."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Initial velocity
    assert game.bird.vy == 0.0
    
    # Flap the bird
    game.flap()
    
    # Velocity should change
    assert game.bird.vy == -8.0  # flap_impulse value


def test_game_scoring():
    """Test scoring when bird passes a pipe."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe that the bird can pass
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird at the trailing edge of the pipe (should trigger scoring)
    game.bird.x = 360  # bird x is at the trailing edge of pipe (300 + 60)
    game.bird.y = 300  # somewhere in the gap
    
    # Step to trigger scoring logic
    game.step()
    
    # Score should be 1
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_detection():
    """Test collision detection in the game."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe that will cause collision
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 320
    game.bird.y = 200  # Upper pipe
    
    # Step to trigger collision
    game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Add score and make game over
    game.score = 5
    game.state = 'game_over'
    game.bird.alive = False
    
    # Reset game
    game.reset()
    
    # All values should be reset
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_completion():
    """Test game completion when configured and no pipes remain."""
    game = Game(400, 600, 0.5, 3.0)
    game.end_when_no_pipes = True
    
    # Add a pipe, then move it off screen
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Move pipe completely off screen
    for _ in range(20):
        game.step()
    
    # Game should be in completed state
    assert game.state == 'completed'