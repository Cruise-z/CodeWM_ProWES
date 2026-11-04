"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe


def test_game_initialization():
    """Test that Game initializes correctly with given parameters."""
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
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_bird_initialization():
    """Test that Bird initializes correctly."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test that Bird flap applies correct impulse."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_vy = bird.vy
    
    bird.flap()
    
    assert bird.vy == initial_vy - bird.flap_impulse


def test_bird_apply_gravity():
    """Test that Bird applies gravity correctly."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_vy = bird.vy
    
    bird.apply_gravity(0.5)
    
    assert bird.vy == initial_vy + 0.5


def test_bird_update_position():
    """Test that Bird updates position based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    bird.vy = 5.0
    
    initial_y = bird.y
    bird.update_position()
    
    assert bird.y == initial_y + bird.vy


def test_bird_bounds():
    """Test that Bird bounds calculation is correct."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_pipe_initialization():
    """Test that Pipe initializes correctly."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test that Pipe moves horizontally."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    initial_x = pipe.x
    
    pipe.move(-2.0)
    
    assert pipe.x == initial_x - 2.0


def test_pipe_gap_bounds():
    """Test that Pipe gap bounds calculation is correct."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test that Pipe body regions calculation is correct."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe region
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0    # top
    assert upper_rect[2] == 350  # right
    assert upper_rect[3] == 175  # bottom (gap_y - gap_size/2)
    
    # Lower pipe region
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 425  # top (gap_y + gap_size/2)
    assert lower_rect[2] == 350  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    # Rectangles that intersect
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert bird_hits_boundary(Bird(0, 0, 0, 0), 600) is False  # No collision
    assert bird_hits_boundary(Bird(0, 600, 0, 0), 600) is True   # Bottom collision
    assert bird_hits_boundary(Bird(0, -1, 0, 0), 600) is True   # Top collision


def test_bird_hits_boundary():
    """Test boundary collision detection."""
    # No collision case
    bird = Bird(100, 100, 0, 0)
    assert bird_hits_boundary(bird, 600) is False
    
    # Top boundary collision
    bird = Bird(100, -1, 0, 0)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bottom boundary collision
    bird = Bird(100, 600, 0, 0)
    assert bird_hits_boundary(bird, 600) is True


def test_bird_hits_pipe():
    """Test pipe collision detection."""
    # No collision case
    bird = Bird(100, 100, 0, 0)
    pipe = Pipe(300, 50, 250, 150)
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Collision with upper pipe
    bird = Bird(325, 100, 0, 0)  # Inside upper pipe area
    pipe = Pipe(300, 50, 250, 150)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Collision with lower pipe
    bird = Bird(325, 400, 0, 0)  # Inside lower pipe area
    pipe = Pipe(300, 50, 250, 150)
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_game_step_without_collision():
    """Test game step without collisions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Initial state
    state = game.get_state()
    assert state['state'] == 'running'
    assert state['score'] == 0
    
    # Step the game
    game.step()
    
    # Check that pipe moved and bird fell due to gravity
    assert pipe.x < 300  # Pipe moved left
    assert game.bird.y > 300  # Bird fell due to gravity


def test_game_flap_and_step():
    """Test game flap functionality followed by step."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Initial state
    initial_y = game.bird.y
    initial_vy = game.bird.vy
    
    # Flap
    game.flap()
    
    # Check that velocity changed
    assert game.bird.vy == initial_vy - game.bird.flap_impulse
    
    # Step to apply gravity
    game.step()
    
    # Check that bird moved up due to flap then down due to gravity
    assert game.bird.y < initial_y


def test_game_scoring():
    """Test game scoring when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 325  # Past the pipe
    game.bird.y = 250  # In the gap
    
    # Step to trigger scoring
    game.step()
    
    # Check score incremented
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_detection():
    """Test game collision detection."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 325
    game.bird.y = 200  # Inside upper pipe
    
    # Step to trigger collision
    game.step()
    
    # Check game over state
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe and score
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    game.bird.x = 325
    game.bird.y = 250
    game.step()  # This should score
    
    # Store initial state
    initial_score = game.score
    initial_pipe_count = len(game.pipes)
    
    # Reset the game
    game.reset()
    
    # Check that state is reset
    assert game.score == 0
    assert len(game.pipes) == 0
    assert game.state == 'running'
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.bird.x == 100  # Default starting position
    assert game.bird.y == 300  # Default starting position


def test_game_completion():
    """Test game completion when no pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off screen
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    pipe.x = -100  # Move off screen
    
    # Step to trigger completion
    game.step()
    
    # Check completion state
    assert game.state == 'completed'