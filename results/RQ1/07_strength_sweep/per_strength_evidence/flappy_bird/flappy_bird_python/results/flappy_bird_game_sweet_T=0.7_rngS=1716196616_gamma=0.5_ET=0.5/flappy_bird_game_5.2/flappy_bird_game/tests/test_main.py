"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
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
    """Test Bird flap impulse behavior."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    
    bird.flap()
    
    # Flap should apply negative velocity (upward motion)
    assert bird.vy < initial_velocity
    assert bird.alive is True
    assert bird.collided is False


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    gravity = 0.5
    
    bird.apply_gravity(gravity)
    
    # Velocity should increase (become more negative)
    assert bird.vy > initial_velocity
    assert bird.alive is True
    assert bird.collided is False


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_x, initial_y = bird.x, bird.y
    initial_velocity = bird.vy
    
    # Apply gravity and update position
    bird.apply_gravity(0.5)
    bird.update_position()
    
    # Position should change based on velocity
    assert bird.x == initial_x
    assert bird.y != initial_y
    assert bird.vy > initial_velocity


def test_bird_bounds():
    """Test Bird bounding box calculation."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_pipe_initialization():
    """Test Pipe initialization and properties."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    initial_x = pipe.x
    
    pipe.move(-2.0)
    
    # X should decrease by movement amount
    assert pipe.x == initial_x - 2.0
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    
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
    # Non-intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (15, 15, 25, 25)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Touching edges (should not intersect)
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert rects_intersect(rect_a, rect_b) is False


def test_collision_bird_hits_boundary():
    """Test Bird boundary collision detection."""
    # Bird above top boundary
    bird = Bird(x=100, y=0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird below bottom boundary
    bird = Bird(x=100, y=600, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird within boundaries
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_hits_pipe_upper():
    """Test Bird collision with upper pipe segment."""
    bird = Bird(x=100, y=100, width=30, height=20)
    pipe = Pipe(x=90, width=50, gap_y=250, gap_size=150)
    
    # Bird collides with upper pipe
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_collision_bird_hits_pipe_lower():
    """Test Bird collision with lower pipe segment."""
    bird = Bird(x=100, y=500, width=30, height=20)
    pipe = Pipe(x=90, width=50, gap_y=250, gap_size=150)
    
    # Bird collides with lower pipe
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_game_initialization():
    """Test Game initialization and basic properties."""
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
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.alive is True


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test game step when no pipes exist."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Initial state
    initial_state = game.get_state()
    assert initial_state['score'] == 0
    assert initial_state['game_over'] is False
    assert initial_state['completed'] is False
    
    # Step the game
    game.step()
    
    # State should remain unchanged since no pipes
    current_state = game.get_state()
    assert current_state['score'] == 0
    assert current_state['game_over'] is False
    assert current_state['completed'] is False


def test_game_step_with_pipes():
    """Test game step with pipes present."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Step the game
    game.step()
    
    # Check that pipe moved and game state unchanged
    assert game.pipes[0].x == 298  # Moved by pipe_speed
    assert game.score == 0
    assert game.state == 'running'


def test_game_flap():
    """Test Bird flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    initial_velocity = game.bird.vy
    game.flap()
    
    # Velocity should have changed due to flap
    assert game.bird.vy < initial_velocity
    assert game.bird.alive is True


def test_game_scoring():
    """Test scoring when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    
    # Move bird past pipe
    game.bird.x = 140  # Past pipe edge
    
    # Step until bird passes pipe
    game.step()
    
    # Check that score increased and pipe marked as scored
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_detection():
    """Test game collision detection."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe that will cause collision
    game.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    
    # Move bird to collide with pipe
    game.bird.x = 110
    game.bird.y = 100  # Above gap
    
    # Step to trigger collision
    game.step()
    
    # Game should be over and bird marked as collided
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe and score
    game.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    game.bird.x = 140  # Past pipe
    game.step()  # Trigger scoring
    
    # Verify initial conditions
    assert game.score == 1
    assert len(game.pipes) == 1
    
    # Reset the game
    game.reset()
    
    # Check that everything is reset properly
    assert game.score == 0
    assert len(game.pipes) == 0
    assert game.state == 'running'
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_completion():
    """Test game completion when no active pipes and configured."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off-screen
    game.add_pipe(x=-50, width=50, gap_y=250, gap_size=150)
    
    # Step until pipe is removed
    while len(game.pipes) > 0:
        game.step()
    
    # Game should be completed
    assert game.state == 'completed'