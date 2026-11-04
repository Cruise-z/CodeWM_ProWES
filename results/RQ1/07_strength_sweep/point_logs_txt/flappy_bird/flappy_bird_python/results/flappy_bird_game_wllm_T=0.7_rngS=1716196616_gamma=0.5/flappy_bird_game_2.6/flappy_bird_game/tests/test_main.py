"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic behavior of the game mechanics
using pytest.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_bird_initialization():
    """Test Bird initialization and basic properties."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    
    # Flap should apply upward impulse
    bird.flap()
    assert bird.vy == initial_velocity - bird.flap_impulse


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    
    # Apply gravity
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_velocity + gravity


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_x, initial_y = bird.x, bird.y
    initial_velocity = bird.vy
    
    # Update position
    bird.update_position()
    assert bird.x == initial_x
    assert bird.y == initial_y + initial_velocity


def test_bird_bounds():
    """Test Bird bounding box calculation."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    bird.vy = 5.0
    bird.alive = False
    
    # Reset bird
    bird.reset(x=200, y=400)
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization and basic properties."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    initial_x = pipe.x
    
    # Move pipe
    dx = 3.0
    pipe.move(dx)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe region
    upper_left, upper_top, upper_right, upper_bottom = upper_rect
    assert upper_left == 200
    assert upper_top == 0
    assert upper_right == 250
    assert upper_bottom == 175  # gap_y - gap_size/2
    
    # Lower pipe region
    lower_left, lower_top, lower_right, lower_bottom = lower_rect
    assert lower_left == 200
    assert lower_top == 425  # gap_y + gap_size/2
    assert lower_right == 250
    assert lower_bottom == 600


def test_collision_bird_boundary():
    """Test Bird boundary collision detection."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    # Test collision with bottom boundary
    bird = Bird(x=100, y=600, width=30, height=20)
    result = bird_hits_boundary(bird, world_height=600)
    assert result is True
    
    # Test collision with top boundary
    bird = Bird(x=100, y=0, width=30, height=20)
    result = bird_hits_boundary(bird, world_height=600)
    assert result is True
    
    # Test no collision
    bird = Bird(x=100, y=300, width=30, height=20)
    result = bird_hits_boundary(bird, world_height=600)
    assert result is False


def test_collision_bird_pipe_upper():
    """Test Bird collision with upper pipe region."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    # Create a pipe
    pipe = Pipe(x=200, width=50, gap_y=300, gap_size=150)
    
    # Create a bird that hits the upper pipe
    bird = Bird(x=220, y=150, width=30, height=20)
    
    result = bird_hits_pipe(bird, pipe, world_height=600)
    assert result is True


def test_collision_bird_pipe_lower():
    """Test Bird collision with lower pipe region."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    # Create a pipe
    pipe = Pipe(x=200, width=50, gap_y=300, gap_size=150)
    
    # Create a bird that hits the lower pipe
    bird = Bird(x=220, y=450, width=30, height=20)
    
    result = bird_hits_pipe(bird, pipe, world_height=600)
    assert result is True


def test_collision_rect_intersect():
    """Test rectangle intersection function."""
    from flappy_bird_game.collision import rects_intersect
    
    # Rectangles that intersect
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Rectangles that don't intersect
    rect_a = (0, 0, 5, 5)
    rect_b = (10, 10, 15, 15)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Rectangles touching at edges
    rect_a = (0, 0, 5, 5)
    rect_b = (5, 0, 10, 5)
    assert rects_intersect(rect_a, rect_b) is True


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
    assert game.end_when_no_pipes is True


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_collision():
    """Test game step without collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Step the game
    game.step()
    
    # Check that the pipe has moved
    assert game.pipes[0].x < 200
    
    # Check that the bird is still alive
    assert game.bird.alive is True
    assert game.state == 'running'


def test_game_flap():
    """Test game flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Store initial velocity
    initial_velocity = game.bird.vy
    
    # Flap
    game.flap()
    
    # Check that velocity changed
    assert game.bird.vy == initial_velocity - game.bird.flap_impulse


def test_game_collision_with_boundary():
    """Test game over when bird hits boundary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Move bird to bottom boundary
    game.bird.y = 600
    
    # Step to trigger collision
    game.step()
    
    # Check game over state
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_collision_with_pipe():
    """Test game over when bird hits a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    
    # Move bird to hit the pipe
    game.bird.x = 120
    game.bird.y = 300
    
    # Step to trigger collision
    game.step()
    
    # Check game over state
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test scoring when bird passes through a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 120  # Past pipe's right edge
    game.bird.y = 300
    
    # Step to trigger scoring
    game.step()
    
    # Check that score increased
    assert game.score == 1


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    
    # Move bird to trigger some state changes
    game.bird.x = 120
    game.bird.y = 300
    
    # Step to trigger scoring and potentially game over
    game.step()
    
    # Reset the game
    game.reset()
    
    # Check that everything is back to initial state
    assert game.score == 0
    assert game.state == 'running'
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.bird.x == 100  # Default bird starting position
    assert game.bird.y == 300  # Default bird starting position
    assert len(game.pipes) == 0


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    state = game.get_state()
    
    expected_keys = {'score', 'game_over', 'completed', 'bird', 'pipes'}
    actual_keys = set(state.keys())
    
    assert expected_keys.issubset(actual_keys)
    
    # Check bird data
    assert 'x' in state['bird']
    assert 'y' in state['bird']
    assert 'vy' in state['bird']
    
    # Check pipes data
    assert isinstance(state['pipes'], list)