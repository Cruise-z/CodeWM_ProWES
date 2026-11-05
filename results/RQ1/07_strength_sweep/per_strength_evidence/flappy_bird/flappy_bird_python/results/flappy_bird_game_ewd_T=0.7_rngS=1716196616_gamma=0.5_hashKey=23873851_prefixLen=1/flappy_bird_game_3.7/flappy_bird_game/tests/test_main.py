"""
Test suite for the Flappy Bird game implementation.
Tests cover core game logic, deterministic behavior, and state transitions.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_game_initialization():
    """Test that Game initializes with correct default values."""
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
    assert game.state == "running"
    assert game.end_when_no_pipes is True
    assert isinstance(game.bird, Bird)
    assert len(game.pipes) == 0


def test_bird_initialization():
    """Test that Bird initializes with correct default values."""
    bird = Bird(x=100, y=300, width=30, height=30)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test that Bird flap applies correct impulse."""
    bird = Bird(x=100, y=300, width=30, height=30)
    
    # Store initial velocity
    initial_vy = bird.vy
    
    # Apply flap
    bird.flap()
    
    # Check that velocity changed by flap_impulse
    expected_vy = initial_vy - bird.flap_impulse
    assert bird.vy == expected_vy


def test_bird_gravity():
    """Test that Bird applies gravity correctly."""
    bird = Bird(x=100, y=300, width=30, height=30)
    
    # Apply gravity multiple times
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == gravity
    
    bird.apply_gravity(gravity)
    assert bird.vy == 2 * gravity


def test_bird_update_position():
    """Test that Bird updates position correctly based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=30)
    
    # Set velocity
    bird.vy = 5.0
    
    # Update position
    initial_x, initial_y = bird.x, bird.y
    bird.update_position()
    
    assert bird.x == initial_x
    assert bird.y == initial_y + 5.0


def test_bird_boundaries():
    """Test that Bird collision with boundaries works correctly."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Test collision with top boundary
    bird = Bird(x=100, y=0, width=30, height=30)
    assert game.bird_hits_boundary(bird, game.world_height) is True
    
    # Test collision with bottom boundary
    bird = Bird(x=100, y=600, width=30, height=30)
    assert game.bird_hits_boundary(bird, game.world_height) is True
    
    # Test no collision
    bird = Bird(x=100, y=300, width=30, height=30)
    assert game.bird_hits_boundary(bird, game.world_height) is False


def test_pipe_initialization():
    """Test that Pipe initializes with correct values."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_movement():
    """Test that Pipe moves horizontally correctly."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Move pipe
    dx = 3.0
    pipe.move(dx)
    
    assert pipe.x == 300 - dx


def test_pipe_gap_bounds():
    """Test that Pipe calculates gap bounds correctly."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test that Pipe calculates body regions correctly."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Calculate body regions
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    
    # Upper pipe region (from top to gap_top)
    expected_upper = (300, 0, 300 + 60, 250 - 150 / 2)
    assert upper_rect == expected_upper
    
    # Lower pipe region (from gap_bottom to bottom)
    expected_lower = (300, 250 + 150 / 2, 300 + 60, 600)
    assert lower_rect == expected_lower


def test_collision_detection():
    """Test collision detection between bird and boundaries/pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Test bird-boundary collision
    bird = Bird(x=100, y=0, width=30, height=30)
    assert game.bird_hits_boundary(bird, game.world_height) is True
    
    # Test bird-pipe collision (no collision)
    pipe = Pipe(x=300, width=60, gap_y=300, gap_size=150)
    bird = Bird(x=200, y=200, width=30, height=30)
    assert game.bird_hits_pipe(bird, pipe, game.world_height) is False
    
    # Test bird-pipe collision (collision with upper pipe)
    bird = Bird(x=320, y=100, width=30, height=30)
    assert game.bird_hits_pipe(bird, pipe, game.world_height) is True
    
    # Test bird-pipe collision (collision with lower pipe)
    bird = Bird(x=320, y=400, width=30, height=30)
    assert game.bird_hits_pipe(bird, pipe, game.world_height) is True


def test_game_step_no_pipes():
    """Test Game step with no pipes and no collisions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Take a few steps
    for _ in range(5):
        game.step()
    
    # Should still be running and no score
    assert game.state == "running"
    assert game.score == 0


def test_game_step_with_collision():
    """Test Game step with bird hitting boundary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Place bird at top boundary
    game.bird.y = 0
    game.bird.vy = 0
    
    # Take a step - should result in game over
    game.step()
    
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_scoring():
    """Test scoring when bird passes through pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    
    # Position bird to pass through the pipe
    game.bird.x = 360  # Past the pipe's right edge
    game.bird.y = 300  # In the middle of the gap
    
    # Take a step - should score
    game.step()
    
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test resetting the game state."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    pipe = game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    game.bird.x = 360
    game.bird.y = 300
    game.step()  # Score
    
    # Verify state before reset
    assert game.score == 1
    assert len(game.pipes) == 1
    
    # Reset game
    game.reset()
    
    # Verify state after reset
    assert game.score == 0
    assert len(game.pipes) == 0
    assert game.state == "running"
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.bird.x == 100  # Default position
    assert game.bird.y == 300  # Default position


def test_game_completion():
    """Test game completion when no pipes remain and end_when_no_pipes is True."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    
    # Move pipe off screen
    pipe.x = -100
    
    # Take a step - should result in game completion since no active pipes remain
    game.step()
    
    assert game.state == "completed"


def test_deterministic_behavior():
    """Test that game behaves deterministically."""
    # Create two identical games
    game1 = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game2 = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add identical pipes to both games
    pipe1 = game1.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    pipe2 = game2.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    
    # Take same number of steps
    for i in range(5):
        # Flap occasionally to create different vertical motions
        if i % 2 == 0:
            game1.flap()
        if i % 3 == 0:
            game2.flap()
        
        game1.step()
        game2.step()
    
    # Both games should have same state
    assert game1.get_state() == game2.get_state()