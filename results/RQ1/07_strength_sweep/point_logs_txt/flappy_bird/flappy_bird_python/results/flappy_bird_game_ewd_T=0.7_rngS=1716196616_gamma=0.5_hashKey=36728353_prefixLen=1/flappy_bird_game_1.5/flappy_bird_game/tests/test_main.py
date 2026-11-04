"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game
without any GUI or real-time input dependencies.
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
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Initial state
    assert bird.vy == 0.0
    
    # Flap should apply positive impulse
    bird.flap()
    assert bird.vy == -8.0  # Default flap_impulse
    
    # Second flap should stack
    bird.flap()
    assert bird.vy == -16.0


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Apply gravity multiple times
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5
    
    bird.apply_gravity(0.5)
    assert bird.vy == 1.0


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Initial position
    assert bird.x == 100.0
    assert bird.y == 300.0
    
    # Update with positive velocity
    bird.vy = 5.0
    bird.update_position()
    assert bird.y == 305.0
    
    # Update with negative velocity
    bird.vy = -3.0
    bird.update_position()
    assert bird.y == 302.0


def test_bird_bounds():
    """Test Bird boundary calculation."""
    bird = Bird(x=100.0, y=200.0, width=30, height=30)
    
    left, top, right, bottom = bird.bounds()
    assert left == 100.0
    assert top == 200.0
    assert right == 130.0
    assert bottom == 230.0


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Modify bird state
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    
    # Reset
    bird.reset(x=200.0, y=400.0)
    
    assert bird.x == 200.0
    assert bird.y == 400.0
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization and properties."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    assert pipe.x == 300.0
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    # Move pipe
    pipe.move(-3.0)
    assert pipe.x == 297.0


def test_pipe_gap_bounds():
    """Test Pipe gap boundary calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 200.0
    assert gap_bottom == 350.0


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe region
    assert upper_rect[0] == 300.0  # left
    assert upper_rect[1] == 0.0    # top
    assert upper_rect[2] == 360.0  # right
    assert upper_rect[3] == 200.0  # bottom
    
    # Lower pipe region
    assert lower_rect[0] == 300.0  # left
    assert lower_rect[1] == 350.0  # top
    assert lower_rect[2] == 360.0  # right
    assert lower_rect[3] == 600.0  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection logic."""
    # Non-intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (15, 15, 25, 25)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Touching edges
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert rects_intersect(rect_a, rect_b) is False  # Not intersecting


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    # Bird below bottom boundary
    bird = Bird(x=100.0, y=600.0, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird above top boundary
    bird = Bird(x=100.0, y=0.0, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird within boundaries
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_hits_pipe_upper():
    """Test bird collision with upper pipe region."""
    bird = Bird(x=320.0, y=180.0, width=30, height=30)
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    # Bird collides with upper pipe
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_collision_bird_hits_pipe_lower():
    """Test bird collision with lower pipe region."""
    bird = Bird(x=320.0, y=370.0, width=30, height=30)
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    # Bird collides with lower pipe
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_collision_bird_misses_pipe():
    """Test bird missing pipe entirely."""
    bird = Bird(x=320.0, y=300.0, width=30, height=30)
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    # Bird passes through gap safely
    assert bird_hits_pipe(bird, pipe, 600) is False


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
    assert game.bird.x == 100.0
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
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test stepping without pipes."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Initial state
    initial_state = game.get_state()
    assert initial_state['state'] == 'running'
    assert initial_state['score'] == 0
    
    # Step the game
    game.step()
    
    # Should still be running
    state = game.get_state()
    assert state['state'] == 'running'
    assert state['score'] == 0


def test_game_flap():
    """Test flap action."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Initial velocity
    assert game.bird.vy == 0.0
    
    # Flap
    game.flap()
    
    # Velocity should change
    assert game.bird.vy == -8.0


def test_game_step_with_boundary_collision():
    """Test game step resulting in boundary collision."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Move bird to bottom boundary
    game.bird.y = 600.0
    game.bird.vy = 0.0
    
    # Step to trigger collision
    game.step()
    
    # Game should be over
    state = game.get_state()
    assert state['state'] == 'game_over'
    assert game.bird.collided is True


def test_game_step_with_pipe_collision():
    """Test game step resulting in pipe collision."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add a pipe that will collide
    game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    
    # Position bird to hit pipe
    game.bird.x = 120.0
    game.bird.y = 250.0
    game.bird.vy = 0.0
    
    # Step to trigger collision
    game.step()
    
    # Game should be over
    state = game.get_state()
    assert state['state'] == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test scoring when bird passes pipes."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add a pipe
    pipe = game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    
    # Position bird to pass the pipe
    game.bird.x = 150.0  # After pipe x position
    game.bird.y = 300.0
    game.bird.vy = 0.0
    
    # Step to trigger scoring
    game.step()
    
    # Score should increase
    state = game.get_state()
    assert state['score'] == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add a pipe and score
    game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    game.bird.x = 150.0
    game.step()
    
    # Verify game has changed
    assert game.score == 1
    assert len(game.pipes) == 1
    
    # Reset game
    game.reset()
    
    # Game should be back to initial state
    state = game.get_state()
    assert state['score'] == 0
    assert state['state'] == 'running'
    assert len(game.pipes) == 0
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_completion():
    """Test game completion when no pipes remain."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add a pipe and move it off screen
    game.add_pipe(x=-100, width=60, gap_y=200, gap_size=150)
    game.bird.x = 50.0
    game.bird.y = 300.0
    
    # Step to make pipe inactive
    game.step()
    
    # Game should be completed
    state = game.get_state()
    assert state['state'] == 'completed'